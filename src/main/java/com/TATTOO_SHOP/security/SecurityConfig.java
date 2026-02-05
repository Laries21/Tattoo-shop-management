package com.TATTOO_SHOP.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final JwtFilter jwtFilter;

    public SecurityConfig(JwtFilter jwtFilter) {
        this.jwtFilter = jwtFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
            .csrf(csrf -> csrf.disable())
            .formLogin(form -> form.disable())
            .httpBasic(basic -> basic.disable())

            .sessionManagement(session ->
                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )

            .authorizeHttpRequests(auth -> auth

            		// ✅ PUBLIC PAGES
            	    .requestMatchers(
            	        "/",
            	        "/index",
            	        "/home",
            	        "/tattoos",
            	        "/book/**",

            	        "/admin/login",      // 🔥 REQUIRED
            	        "/admin/logout",

            	        "/css/**",
            	        "/js/**",
            	        "/images/**"
            	    ).permitAll()

                // 🔓 Public APIs
                .requestMatchers(
                    "/api/admin/login",
                    "/api/tattoos/**",
                    "/api/bookings/**"
                ).permitAll()

                // 🔒 Protected APIs
                .requestMatchers("/api/admin/**").authenticated()

                .anyRequest().permitAll()
            )

            .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    // 🚫 Disable default Spring Security user
    @Bean
    public UserDetailsService userDetailsService() {
        return username -> {
            throw new UnsupportedOperationException("JWT-only security");
        };
    }
}
