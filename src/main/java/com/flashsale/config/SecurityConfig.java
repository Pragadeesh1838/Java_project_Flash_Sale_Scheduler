package com.flashsale.config;

import org.springframework.security.config.Customizer; // Ensure this is imported
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.boot.CommandLineRunner; // Ensure this is imported

// Need these for DB user loading
import com.flashsale.model.User;
import com.flashsale.repository.UserRepository;


@Configuration
@EnableWebSecurity
public class SecurityConfig {

    // Bean to encode passwords
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // Bean to load user details from the database
    @Bean
    public UserDetailsService userDetailsService(UserRepository userRepository) {
        return username -> {
            // Find user by email (using the method we added to UserRepository)
            User user = userRepository.findByEmail(username)
                 .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + username));

            // Build Spring Security User
            return org.springframework.security.core.userdetails.User.builder()
                    .username(user.getEmail()) // Use email as the username for login
                    .password(user.getPassword()) // Password MUST be encoded in the DB
                    .roles(user.getRole()) // Role should be "ADMIN" or "CUSTOMER"
                    .build();
        };
    }

    // Bean to add demo users to the database on application startup
    @Bean
    CommandLineRunner initDatabase(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            // Create admin user if not exists
            if (userRepository.findByEmail("admin@example.com").isEmpty()) {
                User admin = new User();
                admin.setName("Admin User");
                admin.setEmail("admin@example.com");
                admin.setPassword(passwordEncoder.encode("adminpass")); // Encode password
                admin.setRole("ADMIN");
                userRepository.save(admin);
                System.out.println(">>> Created admin user (ID: " + admin.getUserId() + ")");
            }

            // Create customer user if not exists
            if (userRepository.findByEmail("customer@example.com").isEmpty()) {
                User customer = new User();
                customer.setName("Customer User");
                customer.setEmail("customer@example.com");
                customer.setPassword(passwordEncoder.encode("customerpass")); // Encode password
                customer.setRole("CUSTOMER");
                userRepository.save(customer);
                System.out.println(">>> Created customer user (ID: " + customer.getUserId() + ")");
            }
        };
    }

    // Bean to configure security rules (authorization) and login method
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
         http
            .csrf(csrf -> csrf.disable()) // Keep CSRF disabled for simplicity
            .authorizeHttpRequests(auth -> auth
                // Admin restrictions (Still useful if API access changes later)
                // .requestMatchers(HttpMethod.POST, "/api/products").hasRole("ADMIN")
                // .requestMatchers(HttpMethod.POST, "/api/flashsales").hasRole("ADMIN")
                // .requestMatchers(HttpMethod.POST, "/api/flashsales/**").hasRole("ADMIN")

                // Customer/Logged-in restrictions
                .requestMatchers("/history").hasRole("CUSTOMER") // Only customers see history page
                .requestMatchers("/buy/**", "/order/**").authenticated() // Must be logged in for checkout process

                // Public access (everyone can see these)
                .requestMatchers("/dashboard", "/flashsales/**", "/products/**").permitAll() // Main web pages
                .requestMatchers("/css/**", "/images/**").permitAll() // Allow CSS and Images

                // *** ALLOW API POSTs for REST Client ***
                .requestMatchers(HttpMethod.POST, "/api/**").permitAll() // Allows creating sales/products without login via API

                .requestMatchers(HttpMethod.GET, "/api/**").permitAll() // Keep GET public

                // Fallback: Any other request needs authentication
                .anyRequest().authenticated()
            )
            // Use a standard web login form provided by Spring Security
            // AND redirect to /dashboard after successful login
            .formLogin(formLogin -> formLogin // <-- This uses the Customizer implicitly
        .defaultSuccessUrl("/dashboard", true)
    )
    // Configure logout: redirect to dashboard after successful logout
    .logout(logout -> logout.logoutSuccessUrl("/dashboard").permitAll());
        return http.build();
    }
}