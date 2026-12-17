package edu.polytech.tp_springboot_usergrouplogs.Config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "My Application API",
                version = "1.0.0",
                description = "REST API Documentation",
                contact = @Contact(
                        name = "Development Team at Polytech",
                        email = "contact@polytech.edu"
                )
        ),
        security = @SecurityRequirement(name = "bearerAuth")
)
// Ajoute le bouton "Authorize" dans Swagger : on y colle le token reçu au login
@SecurityScheme(name = "bearerAuth", type = SecuritySchemeType.HTTP, scheme = "bearer", bearerFormat = "JWT")
public class OpenApiConfig {

}