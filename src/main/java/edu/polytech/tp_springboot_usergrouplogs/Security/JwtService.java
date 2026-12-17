package edu.polytech.tp_springboot_usergrouplogs.Security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

/**
 * Fabrique et vérifie les tokens JWT.
 * Un JWT = un "badge" signé : header.payload.signature
 * - payload : qui est l'utilisateur (subject = son id, + son email) et jusqu'à quand le badge est valable
 * - signature : calculée avec la clé secrète du serveur → impossible à falsifier sans la clé
 */
@Service
public class JwtService {

    private final SecretKey key;
    private final long expirationMs;

    public JwtService(@Value("${app.jwt.secret}") String secret,
                      @Value("${app.jwt.expiration-ms}") long expirationMs) {
        this.key = Keys.hmacShaKeyFor(Decoders.BASE64.decode(secret));
        this.expirationMs = expirationMs;
    }

    /** Crée un token pour cet utilisateur (valable expirationMs millisecondes). */
    public String generateToken(Integer userId, String email) {
        Date now = new Date();
        return Jwts.builder()
                .subject(String.valueOf(userId))   // l'id ne change jamais (l'email peut changer)
                .claim("email", email)
                .issuedAt(now)
                .expiration(new Date(now.getTime() + expirationMs))
                .signWith(key)
                .compact();
    }

    /** Renvoie l'id de l'utilisateur contenu dans le token, ou null si le token est faux ou expiré. */
    public String extractUserId(String token) {
        try {
            Claims claims = Jwts.parser().verifyWith(key).build()
                    .parseSignedClaims(token)
                    .getPayload();
            return claims.getSubject();
        } catch (JwtException | IllegalArgumentException e) {
            return null;
        }
    }
}
