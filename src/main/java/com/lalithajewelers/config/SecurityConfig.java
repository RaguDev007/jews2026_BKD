package com.lalithajewelers.config;

import com.lalithajewelers.security.JwtAuthFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import java.util.List;

/**
 * ================================================================
 * CONFIG LAYER — SecurityConfig
 * ----------------------------------------------------------------
 * Rules of the road for every incoming HTTP request:
 *   - Public storefront + Google login endpoints -> open to everyone
 *   - /api/admin/**  -> MUST carry a valid JWT (see JwtAuthFilter)
 *   - Everything else -> also public (contact form, rate display)
 * Also wires up CORS so the React dev server (localhost:5173) can
 * call this API, and BCrypt for hashing admin passwords.
 * ================================================================
 */
@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthFilter jwtAuthFilter;

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // not needed: we use stateless JWTs, not cookies
            .cors(cors -> cors.configurationSource(corsConfigurationSource()))
            .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authorizeHttpRequests(auth -> auth
                    .requestMatchers("/api/admin/login").permitAll()
                    .requestMatchers("/api/admin/**").authenticated() // everything else under /admin needs the JWT
                    .requestMatchers("/uploads/**").permitAll()       // serve product images publicly
                    .requestMatchers("/oauth2/**", "/login/**").permitAll()
                    .anyRequest().permitAll() // public storefront: products, categories, rates, contact form
            )
            .oauth2Login(oauth -> {}) // enables "Login with Google" for customers (see application.properties)
            .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOrigins(List.of("http://localhost:5173"));
        configuration.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        configuration.setAllowedHeaders(List.of("*"));
        configuration.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }
}
