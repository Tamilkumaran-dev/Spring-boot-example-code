package com.example.JWTDemo.security;


import com.example.JWTDemo.utils.JwtUtil;
import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
@AllArgsConstructor
public class JwtFilter extends OncePerRequestFilter {

    private JwtUtil jwtUtil;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        String autHeader = request.getHeader("Authorization");

        if(autHeader != null && autHeader.startsWith("Bearer ")){
            String pureToken = autHeader.split(" ")[1].trim();
            if(jwtUtil.isValid(pureToken)){
                Claims decodeedToken = jwtUtil.decodeToken(pureToken);
                String email =  decodeedToken.getSubject();

                var auth = new UsernamePasswordAuthenticationToken(email,null, List.of());
                SecurityContextHolder.getContext().setAuthentication(auth);
            }
        }
         filterChain.doFilter(request,response);  // sent after verfying the token we create a authication basic code and send it to other filter chain

    }
}
