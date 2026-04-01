package com.example.demo.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@EnableWebSecurity
@Configuration
public class WebSecurityConfig implements WebMvcConfigurer {

    public void addViewControllers(ViewControllerRegistry registro) {
        registro.addViewController("/login");
    }

    @Bean
    public static BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public UserDetailsService userDetailsService() {

        InMemoryUserDetailsManager manager = new InMemoryUserDetailsManager();

        manager.createUser(User
                .withUsername("user")
                .password(passwordEncoder().encode("1"))
                .roles("USER")
                .build());

        manager.createUser(User
                .withUsername("admin")
                .password(passwordEncoder().encode("1"))
                .roles("ADMIN", "USER")
                .build());

        manager.createUser(User
                .withUsername("coordi")
                .password(passwordEncoder().encode("1"))
                .roles("COORDI")
                .build());

        manager.createUser(User
                .withUsername("alumno")
                .password(passwordEncoder().encode("1"))
                .roles("ALUMNO")
                .build());

        manager.createUser(User
                .withUsername("maestro")
                .password(passwordEncoder().encode("1"))
                .roles("MAESTRO")
                .build());

        return manager;
    }
}