package com.praneeth.expensetracker.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class JwtUtil {
    private final String secretKey = "d43a7fb19ce5026da811c34f9b7e5a2df093b6c147e82a109f55a2d36e44b70c";
    private final long expirationTime = 1000 * 60 * 60;

    // generate jwt
    public String generateJwt(String userName){
        return Jwts.builder()
                .setSubject(userName)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + expirationTime))
                .signWith(SignatureAlgorithm.HS256, secretKey)
                .compact();
    }

    // validate jwt
    public boolean validateJwt(String token, String userName){
        String subject = getUserName(token);
        return subject.contentEquals(userName) && isTokenExpired(token);
    }

    public String getUserName(String token) {
        return getClaims(token).getSubject();
    }

    public boolean isTokenExpired(String token){
        return getClaims(token).getExpiration().before(new Date());
    }

    private Claims getClaims(String token){
        return Jwts.parser()
                .setSigningKey(secretKey)
                .parseClaimsJws(token)
                .getBody();
    }
}
