/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.jsonwebtoken.Claims
 *  io.jsonwebtoken.Jwts
 *  io.jsonwebtoken.io.Decoders
 *  io.jsonwebtoken.security.Keys
 *  jakarta.servlet.http.HttpServletRequest
 *  org.springframework.stereotype.Component
 */
package com.project.fitness.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.HttpServletRequest;
import java.security.Key;
import java.util.Date;
import java.util.List;
import javax.crypto.SecretKey;
import org.springframework.stereotype.Component;

@Component
public class JwtUtils {
    private String jwtSecret = "dGhlLXNlY3JldC1pcy1zby1zZWNyZXQtdGhhdC15b3Utd2lsbC1uZXZlci1rbm93LWl0";
    private int jwtExpiration = 172800000;

    public String getJwtFromHeader(HttpServletRequest request) {
        String bearerToken = request.getHeader("Authorization");
        if (bearerToken != null && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7);
        }
        return null;
    }

    public String generateJwtToken(String userId, String role) {
        return Jwts.builder().subject(userId).claim("roles", List.of(role)).issuedAt(new Date()).expiration(new Date(new Date().getTime() + (long)this.jwtExpiration)).signWith(this.key()).compact();
    }

    public boolean validateJwtToken(String token) {
        try {
            Jwts.parser().verifyWith((SecretKey)this.key()).build().parseSignedClaims((CharSequence)token);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return true;
    }

    public Key key() {
        return Keys.hmacShaKeyFor((byte[])((byte[])Decoders.BASE64.decode(this.jwtSecret)));
    }

    public String getUserIdFromToken(String jwt) {
        return ((Claims)Jwts.parser().verifyWith((SecretKey)this.key()).build().parseSignedClaims((CharSequence)jwt).getPayload()).getSubject();
    }

    public Claims getAllClaims(String jwt) {
        return (Claims)Jwts.parser().verifyWith((SecretKey)this.key()).build().parseSignedClaims((CharSequence)jwt).getPayload();
    }
}
