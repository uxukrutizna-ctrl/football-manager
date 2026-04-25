package com.example.footballmanager.config;

import com.example.footballmanager.model.AppUser;
import com.example.footballmanager.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Value("${app.disable-csrf:false}")
    private boolean disableCsrf;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests((requests) -> requests
                        // Admin-only management endpoints
                        .requestMatchers("/admin/**").hasRole("ADMIN")
                        .requestMatchers("/clubs/save", "/clubs/update/**", "/clubs/delete/**", "/clubs/edit/**").hasRole("ADMIN")
                        .requestMatchers("/players/save", "/players/update-stats", "/players/delete/**", "/players/edit/**").hasRole("ADMIN")
                        // Public and authenticated endpoints
                        .requestMatchers("/profile").authenticated()
                        .requestMatchers("/", "/clubs", "/clubs/**", "/players", "/register", "/login").permitAll()
                        .anyRequest().authenticated()
                )
                .formLogin((form) -> form
                        .loginPage("/login")
                        .defaultSuccessUrl("/clubs", true)
                        .permitAll()
                )
                .logout((logout) -> logout
                        .logoutSuccessUrl("/clubs")
                        .permitAll()
                );

        if (disableCsrf) {
            http.csrf(csrf -> csrf.disable());
        }

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }


    @Bean
    public CommandLineRunner initData(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {

            if (userRepository.findByUsername("admin") == null) {
                AppUser admin = new AppUser();
                admin.setUsername("admin");
                admin.setPassword(passwordEncoder.encode("admin"));
                admin.setRole("ROLE_ADMIN");
                admin.setEmail("admin@football.com");
                userRepository.save(admin);
            }

            if (userRepository.findByUsername("user") == null) {
                AppUser user = new AppUser();
                user.setUsername("user");
                user.setPassword(passwordEncoder.encode("password"));
                user.setRole("ROLE_USER");
                user.setEmail("user@football.com");
                userRepository.save(user);
            }
        };
    }
}