package edu.polytech.tp_springboot_usergrouplogs.security;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.HandlerExceptionResolver;

/**
 * Règles de sécurité de l'API :
 * - /users/login, /users/register, Swagger et /error sont publics
 * - tout le reste exige un token JWT valide (sinon 401)
 * - pas de session côté serveur (STATELESS) : c'est le token qui prouve qui on est
 */
@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http, JwtAuthFilter jwtAuthFilter,
                                                   @Qualifier("handlerExceptionResolver") HandlerExceptionResolver resolver)
            throws Exception {
        http
                .csrf(csrf -> csrf.disable())              // inutile avec un token (pas de cookie de session)
                .cors(Customizer.withDefaults())            // utilise le bean CorsConfigurationSource (CorsConfig)
                .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/users/login", "/users/register", "/error",
                                "/swagger-ui/**", "/swagger-ui.html", "/v3/api-docs/**").permitAll()
                        .anyRequest().authenticated())
                // Pas de token valide : on passe l'erreur à GlobalExceptionHandler,
                // pour renvoyer le même JSON { status, message, errors } que les autres erreurs.
                .exceptionHandling(e -> e.authenticationEntryPoint((request, response, ex) ->
                        resolver.resolveException(request, response, null,
                                new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Token manquant ou expiré"))))
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }

    /** BCrypt : transforme "secret123" en "$2a$10$..." (irréversible, avec un sel aléatoire). */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
