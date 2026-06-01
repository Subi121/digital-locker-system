
package com.examly.springapp.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

// import your JWT filter
// if you don’t have it yet, create a stub class so this compiles
@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    // inject the filter via constructor
    public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .cors()
            .and()
            .csrf(csrf -> csrf.disable()) // disable CSRF for REST APIs
            .authorizeHttpRequests(auth -> auth
                // Always allow preflight requests (CORS OPTIONS)
                .antMatchers(org.springframework.http.HttpMethod.OPTIONS, "/**").permitAll()

                // Swagger docs → open
                .antMatchers(
                    "/v3/api-docs/**",
                    "/swagger-ui/**",
                    "/swagger-ui.html",
                    "/swagger-resources/**",
                    "/webjars/**",
                    "/users/register",
                    "/users/update/{id}",
                    "/users/delete/{id}",
                    "/users/{id}",
                    "/folders/**",
                    "/documents/**",
                    "/auth/**",
                    "/activity-logs/**"
                ).permitAll()

                // // Authentication + folder APIs → open
                // .antMatchers("/auth/**", "/folders/**","/documents/**").permitAll()

                // Admin-only endpoints
                .antMatchers("users/fetch","/admin/**").hasRole("ROLE_ADMIN")

                // // User or Admin → documents & API
                // .antMatchers("/api/**").hasAnyRole("USER", "ADMIN")

                // everything else requires authentication
                .anyRequest().authenticated()
            )
            // add JWT filter before UsernamePasswordAuthenticationFilter
            .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
            // disable form login & HTTP basic for API
             .formLogin(form -> form.disable())
            .httpBasic(httpBasic -> httpBasic.disable());

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
