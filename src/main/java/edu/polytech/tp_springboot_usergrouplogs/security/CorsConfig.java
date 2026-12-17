package edu.polytech.tp_springboot_usergrouplogs.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

// CORS : le navigateur bloque par défaut les appels d'un site (Angular, port 4200)
// vers un autre site (l'API, port 8081). Ici on autorise explicitement le front.
// Depuis l'ajout de Spring Security, la config CORS est un bean lu par SecurityConfig (.cors(...)).
// Les requêtes "preflight" OPTIONS du navigateur sont gérées automatiquement par Spring.
@Configuration
public class CorsConfig {

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowedOrigins(List.of("http://localhost:4200", "http://127.0.0.1:4200")); // le front Angular
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE"));
        config.setAllowedHeaders(List.of("Authorization", "Content-Type"));   // le token JWT + le JSON

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);                       // toutes les routes de l'API
        return source;
    }
}
