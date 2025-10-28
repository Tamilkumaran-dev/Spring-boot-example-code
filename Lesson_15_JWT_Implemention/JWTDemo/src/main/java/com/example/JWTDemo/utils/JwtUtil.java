package com.example.JWTDemo.utils;


import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

    private final static String secret = "This-Secret-must-have-larger-bits-loooooooooooooooooorrrrrrrrrrrrrgggggggggeeeeeee";
    private final static long EXPIRATION = 1000*3000;
    private Key key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8)); // encrypt the key from the secret string

    public String generateToken(String email){
        return Jwts.builder()
                .setSubject(email)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION))
                .signWith(key,SignatureAlgorithm.HS256).compact();

    }

    public Boolean isValid(String token){
        try{
            Claims claims =  Jwts.parser().setSigningKey(key).build().parseSignedClaims(token).getBody();
            if(claims !=  {
                return true;
            }
            else {
                throw new JwtException("Token is invalid");
            }
        }
        catch(JwtException exception){
            System.out.println(exception.getMessage());
            return false;
        }
    }

    public Claims decodeToken(String token){
        return Jwts.parser().setSigningKey(key).build().parseSignedClaims(token).getBody();
    }


}
