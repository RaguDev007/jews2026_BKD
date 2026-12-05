package com.lalithajewelers.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * ================================================================
 * CONFIG LAYER — WebMvcConfig
 * ----------------------------------------------------------------
 * Exposes the local "uploads/products" folder over HTTP so that an
 * image saved at  uploads/products/xyz.jpg  is reachable in the
 * browser at  http://localhost:8080/uploads/products/xyz.jpg
 * — this is the URL the React frontend uses directly as <img src>.
 * ================================================================
 */
@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    @Value("${app.upload.dir}")
    private String uploadDir;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/uploads/products/**")
                .addResourceLocations("file:" + uploadDir + "/");
    }
}
