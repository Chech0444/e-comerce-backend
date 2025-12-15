package com.futstore.backend.security;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

@Configuration
public class SecurityConfig {

    @Autowired
    private JwtAuthFilter jwtAuthFilter;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .cors(cors -> cors.configurationSource(corsConfigurationSource()))  
            .authorizeHttpRequests(auth -> auth
                .requestMatchers(HttpMethod.DELETE, "/api/v1/auth/*").hasRole("ADMIN")
                .requestMatchers(HttpMethod.GET, "/api/v1/auth").hasRole("ADMIN")

                .requestMatchers(HttpMethod.DELETE, "/api/v1/products/*").hasRole("ADMIN")
                .requestMatchers(HttpMethod.POST, "/api/v1/products").hasRole("ADMIN")

                .requestMatchers(HttpMethod.GET, "/api/v1/pedidos").hasRole("ADMIN")
                .requestMatchers(HttpMethod.DELETE, "/api/v1/pedidos/*").hasRole("ADMIN")

                .requestMatchers(HttpMethod.GET, "/api/v1/contactos").hasRole("ADMIN")
                .requestMatchers(HttpMethod.DELETE, "/api/v1/contactos/*").hasRole("ADMIN")

                .requestMatchers(HttpMethod.POST, "/api/v1/pedidos").authenticated()
                .anyRequest().permitAll() 
            )
            .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowedOrigins(List.of("http://localhost:4200")); 
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        config.setAllowedHeaders(List.of("*"));
        config.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config); 
        return source;
    }
}
