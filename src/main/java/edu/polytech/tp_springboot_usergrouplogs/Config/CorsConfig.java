package edu.polytech.tp_springboot_usergrouplogs.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

// CORS : le navigateur bloque par défaut les appels d'un site (Angular, port 4200)
// vers un autre site (l'API, port 8081). Ici on autorise explicitement Angular.
// Depuis l'ajout de Spring Security, la config CORS est un bean lu par SecurityConfig (.cors(...)).
@Configuration
public class CorsConfig {

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowedOrigins(List.of("http://localhost:4200"));            // seulement le front Angular
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        config.setAllowedHeaders(List.of("*"));                                // dont "Authorization" (le token)

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);                       // toutes les routes de l'API
        return source;
    }
}
