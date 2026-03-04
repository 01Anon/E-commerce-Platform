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
        public SecurityFilterChain filterChain(HttpSecurity http,
                        CustomLoginSuccessHandler successHandler) throws Exception {
                http
                                .authorizeHttpRequests(auth -> auth
                                                .requestMatchers("/", "/products", "/products/**").permitAll()
                                                .requestMatchers("/auth/**").permitAll()
                                                .requestMatchers("/admin/**").hasRole("ADMIN")
                                                .anyRequest().authenticated())
                                .formLogin(form -> form
                                                /*
                                                 * loginPage = GET url that SHOWS the login form
                                                 * loginProcessingUrl = POST url that PROCESSES the login
                                                 * successHandler = routes ADMIN to /admin, USER to /
                                                 */
                                                .loginPage("/auth/login")
                                                .loginProcessingUrl("/auth/do-login")
                                                .usernameParameter("email")
                                                .successHandler(successHandler)
                                                .failureUrl("/auth/login?error=true")
                                                .permitAll())
                                .logout(logout -> logout
                                                .logoutUrl("/auth/logout")
                                                .logoutSuccessUrl("/")
                                                .permitAll());
                return http.build();
        }
}
