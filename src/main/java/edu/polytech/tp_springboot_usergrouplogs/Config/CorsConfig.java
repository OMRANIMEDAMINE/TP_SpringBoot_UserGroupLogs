package edu.polytech.tp_springboot_usergrouplogs.Config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

// CORS : le navigateur bloque par défaut les appels d'un site (Angular, port 4200)
// vers un autre site (l'API, port 8081). Ici on autorise explicitement le front.
@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")                                              // toutes les routes de l'API
                .allowedOrigins("http://localhost:4200", "http://127.0.0.1:4200") // le front Angular
                .allowedMethods("GET", "POST", "PUT", "DELETE")
                .allowedHeaders("Content-Type");                                // le JSON
    }
}
