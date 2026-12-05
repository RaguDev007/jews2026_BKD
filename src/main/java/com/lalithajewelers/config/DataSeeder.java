package com.lalithajewelers.config;

import com.lalithajewelers.entity.Admin;
import com.lalithajewelers.repository.AdminRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * ================================================================
 * CONFIG LAYER — DataSeeder
 * ----------------------------------------------------------------
 * Runs once on startup. Creates the FIRST admin account
 * (owner: Prabhas) automatically if none exists yet, so there's
 * always a way to log into the admin panel on a fresh database.
 *
 * ⚠ IMPORTANT: change this password immediately after first login,
 * then either delete this seeder or guard it behind an env flag.
 * ================================================================
 */
@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final AdminRepository adminRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (adminRepository.findByUsername("prabhas").isEmpty()) {
            Admin admin = Admin.builder()
                    .username("prabhas")
                    .passwordHash(passwordEncoder.encode("LalithaJewelers@2026")) // CHANGE after first login
                    .fullName("Prabhas")
                    .isActive(true)
                    .build();
            adminRepository.save(admin);
            System.out.println("================================================");
            System.out.println(" Default admin created -> username: prabhas");
            System.out.println(" Default password: LalithaJewelers@2026");
            System.out.println(" >>> PLEASE CHANGE THIS PASSWORD IMMEDIATELY <<<");
            System.out.println("================================================");
        }
    }
}
