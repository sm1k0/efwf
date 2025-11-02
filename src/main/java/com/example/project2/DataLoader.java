package com.example.project2;

import com.example.project2.model.*;
import com.example.project2.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Set;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired private RoleRepository roleRepository;
    @Autowired private UserRepository userRepository;
    @Autowired private DeveloperRepository developerRepository;
    @Autowired private GenreRepository genreRepository;
    @Autowired private PlatformRepository platformRepository;
    @Autowired private RatingRepository ratingRepository;
    @Autowired private GameRepository gameRepository;
    @Autowired private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        // 1. Роли
        createRoleIfNotExists("ADMIN");
        createRoleIfNotExists("SELLER");
        createRoleIfNotExists("CUSTOMER");

        // 2. Пользователи
        createAdminIfNotExists();
        createSellerIfNotExists();
        createCustomerIfNotExists();
    }

    // === РОЛИ ===
    private void createRoleIfNotExists(String name) {
        if (roleRepository.findByName(name).isEmpty()) {
            Role role = new Role();
            role.setName(name);
            roleRepository.save(role);
        }
    }

    // === ПОЛЬЗОВАТЕЛИ ===
    private void createAdminIfNotExists() {
        if (userRepository.findByUsername("admin").isEmpty()) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setEmail("admin@example.com");
            Role adminRole = roleRepository.findByName("ADMIN").orElseThrow();
            admin.setRoles(Set.of(adminRole));
            userRepository.save(admin);
        }
    }

    private void createSellerIfNotExists() {
        if (userRepository.findByUsername("seller").isEmpty()) {
            User seller = new User();
            seller.setUsername("seller");
            seller.setPassword(passwordEncoder.encode("seller123"));
            seller.setEmail("seller@example.com");
            Role sellerRole = roleRepository.findByName("SELLER").orElseThrow();
            seller.setRoles(Set.of(sellerRole));
            userRepository.save(seller);
        }
    }

    private void createCustomerIfNotExists() {
        if (userRepository.findByUsername("customer").isEmpty()) {
            User customer = new User();
            customer.setUsername("customer");
            customer.setPassword(passwordEncoder.encode("customer123"));
            customer.setEmail("customer@example.com");
            Role customerRole = roleRepository.findByName("CUSTOMER").orElseThrow();
            customer.setRoles(Set.of(customerRole));
            userRepository.save(customer);
        }
    }
}