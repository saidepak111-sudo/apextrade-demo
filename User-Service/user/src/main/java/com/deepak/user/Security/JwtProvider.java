package com.deepak.user.Security;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtProvider {

    @Value("${app.jwt-secret}")
    private String jwtSecret;

    @Value("${app.jwt-expiration-milliseconds}")
    private long jwtExpirationDate;

public String generateToken (Authentication auth) {
       String userId= auth.getName();
       Instant now=Instant.now();
       Instant expiration=now.plus(jwtExpirationDate,ChronoUnit.MILLIS);
       return Jwts.builder()
                   .subject(userId)
                   .issuedAt(Date.from(now))
                   .expiration(Date.from(expiration))
                   .signWith(getKey())
                   .compact();
                    
}
    private SecretKey getKey () {
    return Keys.hmacShaKeyFor(jwtSecret.getBytes());
}

}
