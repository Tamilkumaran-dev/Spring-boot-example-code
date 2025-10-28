package com.example.SpringSecurity.utils;


import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;

@Service
@AllArgsConstructor
@Data
public class JwtUtilClass {

    private static final int expire = 300 * 1000;

    private static final Key key = Keys.secretKeyFor(SignatureAlgorithm.HS256);

    public String generateToken(String username){
        return Jwts.builder()
                .setSubject(username)
                .setIssuer("CompanyName")
                .issuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis()+expire))
                .signWith(key)
                .compact();
    }


    public Boolean isValid(String pureToken) {
        Claims claims = Jwts.parser().setSigningKey(key).build().parseClaimsJws(pureToken).getBody();

        String userName = claims.getSubject();
        Boolean expiry = claims.getExpiration().after(new Date(System.currentTimeMillis()));

        if(userName != null && expiry){
            return true;
        }
        else {
            return false;
        }
    }

    public String getUserName(String token){
        Claims claims = Jwts.parser().setSigningKey(key).build().parseClaimsJws(token).getBody();
        return claims.getSubject();
    }
}
