package org.example.fitnes.security;


import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;

import java.security.Key;

import java.util.Date;
import java.util.List;

@Component
public class JwtUtils {

    private final String jwtSecret = "a9f3d7c8b1e2f4a6d9c0e8f7b5a1c3d4e6f9b8a7c0d2e1f4a5b6c7d8e9f0";
    private final long jwtExpiration = 172_800_000L;


    public String getJwtFromHeader(HttpServletRequest request){
        String bearerToken=request.getHeader("Authorization");

        if(bearerToken !=null && bearerToken.startsWith("Bearer"))
            return bearerToken.substring(7);

        return null;
    }

    public String generateToken(String userId,String role){

        return Jwts.builder()
                .subject(userId)
                .claim("roles", List.of(role))
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + jwtExpiration))
                .signWith(key())
                .compact();
    }



    public boolean ValidateJwtToken(String jwt) {
        try {
            Jwts.parser().verifyWith((SecretKey) key()).build().parseSignedClaims(jwt);
        }catch (Exception e){
            e.printStackTrace();
        }

        return true;
    }

    public String getUserIdToken(String jwt) {
        return  Jwts.parser().verifyWith((SecretKey) key()).build()
                .parseSignedClaims(jwt).getPayload().getSubject();
    }

    public Claims getAllClaims(String jwt) {
        return  Jwts.parser().verifyWith((SecretKey) key()).build()
                .parseSignedClaims(jwt).getPayload();
    }

    public Key key() {
        return  Keys.hmacShaKeyFor(Decoders.BASE64.decode(jwtSecret));

    }


}




