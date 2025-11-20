package com.example.task3.auth;

import com.example.task3.model.User;
import com.example.task3.repo.UserRepo;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
public class JwtService {

    @Value("${jwt.secretKey}")
    public String jwtSecretKey;
    private final UserRepo userRepo;

    public JwtService(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    public SecretKey getSecretKey(){return Keys.hmacShaKeyFor(jwtSecretKey.getBytes(StandardCharsets.UTF_8));}

    public String generateToken(User user){
        return Jwts.builder()
                .claim("userid",user.getId())
                .signWith(getSecretKey())
                .expiration(new Date(System.currentTimeMillis()+100*60*60))
                .issuedAt(new Date(System.currentTimeMillis()+7L * 24 * 60 * 60 * 1000))
                .subject(user.getEmail())
                .compact();
    }

    public String extractUsername(String token){
        return Jwts.parser().verifyWith(getSecretKey()).build().parseSignedClaims(token)
                .getPayload().getSubject();
    }

    public String extractEmail(String token) {
        String email = getUsernameFromToken(token);
        User user=userRepo.findByEmail(email);
        return user.getEmail();
    }
    public String getUsernameFromToken(String token) {
        Claims claims = Jwts.parser()
                .verifyWith(getSecretKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
        return claims.getSubject();
    }

    public boolean isTokenValid(String token) {
        try {
            Claims claims = Jwts.parser()
                    .verifyWith(getSecretKey())
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();

            Date exp = claims.getExpiration();
            return exp.after(new Date()); // valid if not expired
        } catch (JwtException | IllegalArgumentException e) {
            return false; // invalid token
        }
    }
}
