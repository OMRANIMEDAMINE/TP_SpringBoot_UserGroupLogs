package edu.polytech.tp_springboot_usergrouplogs.Config;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.Contact;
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
        )
)
public class OpenApiConfig {

}
