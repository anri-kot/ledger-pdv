package com.ledger.shared.config;

import org.springframework.boot.security.autoconfigure.web.servlet.PathRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.LoginUrlAuthenticationEntryPoint;

import jakarta.servlet.http.HttpServletResponse;

@Configuration 
@EnableMethodSecurity
public class SecurityConfig {
 
    @Bean 
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        var loginEntryPoint = new LoginUrlAuthenticationEntryPoint("/login");
 
        http
            .authorizeHttpRequests(auth -> auth
                .requestMatchers(PathRequest.toStaticResources().atCommonLocations()).permitAll()
                .requestMatchers("/login", "/error").permitAll()
                .requestMatchers("/reports/**", "/purchases/**", "/users/**").hasRole("ADMIN")
                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                .loginPage("/login")
                .defaultSuccessUrl("/", true)
                .permitAll()
            )
            .logout(logout -> logout
                .logoutUrl("/logout") // POST + CSRF
                .logoutSuccessUrl("/login?logout")
            )
            .exceptionHandling(ex -> ex
                .authenticationEntryPoint((request, response, authException) -> {
                    if ("true".equals(request.getHeader("HX-Request"))) {
                        // Sessão expirada numa requisição HTMX: redireciona a página inteira
                        response.setHeader("HX-Redirect", "/login");
                        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                    } else {
                        loginEntryPoint.commence(request, response, authException);
                    }
                })
            );
 
        return http.build();
    }
 
    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}