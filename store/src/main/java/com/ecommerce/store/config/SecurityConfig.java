package com.ecommerce.store.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

        @Bean
        public PasswordEncoder passwordEncoder() {
                return new BCryptPasswordEncoder();
        }

        /*
         * WHY WebSecurityCustomizer?
         * This tells Spring Security to COMPLETELY IGNORE these paths.
         * No filters, no redirects, no authentication checks at all.
         * This is the safest way to serve static files (CSS, JS, images).
         */
        @Bean
        public WebSecurityCustomizer webSecurityCustomizer() {
                return (web) -> web.ignoring()
                                .requestMatchers("/css/**", "/js/**", "/images/**", "/fonts/**");
        }

        @Bean
        public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
                http
                                .authorizeHttpRequests(auth -> auth
                                                .requestMatchers("/", "/products", "/products/**").permitAll()
                                                .requestMatchers("/auth/**").permitAll()
                                                .requestMatchers("/admin/**").hasRole("ADMIN")
                                                .anyRequest().authenticated())
                                .formLogin(form -> form
                                                /*
                                                 * WHY different loginPage and loginProcessingUrl?
                                                 * loginPage = the GET url that SHOWS the login form
                                                 * loginProcessingUrl = the POST url that PROCESSES the login
                                                 * If both are the same, Spring can create a redirect loop.
                                                 * Now: GET /auth/login → shows the form
                                                 * POST /auth/do-login → Spring Security processes credentials
                                                 */
                                                .loginPage("/auth/login")
                                                .loginProcessingUrl("/auth/do-login")
                                                .usernameParameter("email")
                                                .defaultSuccessUrl("/", true)
                                                .failureUrl("/auth/login?error=true")
                                                .permitAll())
                                .logout(logout -> logout
                                                .logoutUrl("/auth/logout")
                                                .logoutSuccessUrl("/")
                                                .permitAll());
                return http.build();
        }
}
