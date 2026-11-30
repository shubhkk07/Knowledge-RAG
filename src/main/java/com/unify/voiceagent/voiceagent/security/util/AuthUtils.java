package com.unify.voiceagent.voiceagent.security.util;

import com.ethlo.time.DateTime;
import com.unify.voiceagent.voiceagent.entity.Users;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import kotlin.collections.builders.MapBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.Date;

@Component
public class AuthUtils {

    @Value("${jwt.secret.key}")
    private String jwtSecretKey;

    private SecretKey generateSecretKey(){
        return Keys.hmacShaKeyFor(jwtSecretKey.getBytes(StandardCharsets.UTF_8));
    }

    public String generateToken(Users user){
        return Jwts.builder()
                .subject(user.getId().toString())
                .claim("userName", user.getUsername())
                .signWith(generateSecretKey())
                .expiration(new Date(System.currentTimeMillis()+ 1000L*60*60*24*3))
                .compact();
    }

    public Long userIdFromToken(String token){
        final Claims claims = verifyToken(token);
        return Long.valueOf(claims.getSubject());
    }

    public Claims verifyToken(String token){
        return Jwts.parser()
                .verifyWith(generateSecretKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
}
