package edu.polytech.tp_springboot_usergrouplogs.security;

import edu.polytech.tp_springboot_usergrouplogs.DTO.MyApiResponse;
import edu.polytech.tp_springboot_usergrouplogs.Repository.UserRepository;
import edu.polytech.tp_springboot_usergrouplogs.entities.User;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

/**
 * Tout ce qui concerne l'authentification : inscription, connexion (JWT),
 * utilisateur connecté et changement de mot de passe.
 * Les URLs restent sous /users (/users/register, /users/login, /users/me, /users/{id}/password).
 */
@Tag(name = "Authentification", description = "Inscription, connexion (JWT), utilisateur connecté, mot de passe")
@RestController
@RequestMapping("/users")
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;   // BCrypt (défini dans SecurityConfig)
    private final JwtService jwtService;

    public AuthController(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    // POST /users/register   Body JSON : { "name": "Amine", "email": "amine@test.com", "password": "secret123" }
    // Route PUBLIQUE : crée le compte (mot de passe haché) et renvoie directement un token JWT.
    @Operation(summary = "S'inscrire",
            description = "Crée un nouveau compte et renvoie un token JWT (l'utilisateur est connecté directement).")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Compte créé : token + utilisateur"),
            @ApiResponse(responseCode = "400", description = "Champs manquants ou invalides", content = @Content),
            @ApiResponse(responseCode = "409", description = "Email déjà utilisé", content = @Content)
    })
    @PostMapping("/register")
    public ResponseEntity<MyApiResponse<LoginResponse>> register(@Valid @RequestBody RegisterDTO dto) {
        String email = dto.getEmail().trim();
        if (userRepository.existsByEmailIgnoreCase(email)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Un utilisateur avec cet email existe déjà");
        }
        User user = new User();
        user.setName(dto.getName().trim());
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        userRepository.save(user);

        String token = jwtService.generateToken(user.getId(), user.getEmail());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(MyApiResponse.success("Inscription réussie", new LoginResponse(token, user)));
    }

    // POST /users/login   Body JSON : { "email": "amine@test.com", "password": "secret123" }
    // On cherche l'utilisateur par email, on compare le mot de passe avec le hash BCrypt,
    // et si c'est bon on renvoie un token JWT + l'utilisateur.
    // Même message d'erreur pour "email inconnu" et "mauvais mot de passe" : on ne révèle pas quels emails existent.
    @Operation(summary = "Se connecter",
            description = "Vérifie l'email et le mot de passe (BCrypt) et renvoie un token JWT.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Connexion réussie : token + utilisateur"),
            @ApiResponse(responseCode = "400", description = "Email ou mot de passe manquant / invalide", content = @Content),
            @ApiResponse(responseCode = "401", description = "Email inconnu ou mot de passe incorrect", content = @Content)
    })
    @PostMapping("/login")
    public MyApiResponse<LoginResponse> login(@Valid @RequestBody UserAuthDTO auth) {
        User user = userRepository.findFirstByEmailIgnoreCase(auth.getEmail().trim())
                .filter(u -> passwordEncoder.matches(auth.getPassword(), u.getPassword()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Email ou mot de passe incorrect"));

        String token = jwtService.generateToken(user.getId(), user.getEmail());
        return MyApiResponse.success("Connexion réussie", new LoginResponse(token, user));
    }

    // GET /users/me : l'utilisateur à qui appartient le token
    @Operation(summary = "Utilisateur connecté", description = "Renvoie l'utilisateur correspondant au token JWT envoyé.")
    @GetMapping("/me")
    public User me(Authentication authentication) {
        Integer userId = Integer.valueOf(authentication.getName()); // id rempli par JwtAuthFilter
        return findUser(userId);
    }

    // PUT /users/2/password   Body JSON : { "currentPassword": "secret123", "newPassword": "nouveau123" }
    @Operation(summary = "Changer son mot de passe",
            description = "Seul l'utilisateur connecté peut changer SON mot de passe, en donnant l'actuel.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Mot de passe modifié"),
            @ApiResponse(responseCode = "400", description = "Mot de passe actuel incorrect ou nouveau trop court", content = @Content),
            @ApiResponse(responseCode = "403", description = "Ce n'est pas votre compte", content = @Content)
    })
    @PutMapping("/{id}/password")
    public MyApiResponse<Void> changePassword(@PathVariable Integer id,
                                              @Valid @RequestBody ChangePasswordDTO dto,
                                              Authentication authentication) {
        if (!id.toString().equals(authentication.getName())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Vous ne pouvez changer que votre propre mot de passe");
        }
        User user = findUser(id);
        if (!passwordEncoder.matches(dto.getCurrentPassword(), user.getPassword())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Mot de passe actuel incorrect");
        }
        user.setPassword(passwordEncoder.encode(dto.getNewPassword()));
        userRepository.save(user);
        return MyApiResponse.success("Mot de passe modifié", null);
    }

    private User findUser(Integer id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User " + id + " introuvable"));
    }
}
