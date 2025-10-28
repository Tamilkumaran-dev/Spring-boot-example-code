package com.example.SpringSecurity.security;

import com.example.SpringSecurity.entity.Roles;
import com.example.SpringSecurity.entity.User;
import com.example.SpringSecurity.repository.RoleRepo;
import com.example.SpringSecurity.repository.UserRepo;
import com.example.SpringSecurity.utils.JwtUtilClass;
import io.jsonwebtoken.Jwts;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;


@Service
@AllArgsConstructor
public class JwtFilter extends OncePerRequestFilter {

    private JwtUtilClass jwtUtil;
    private UserRepo userRepo;
    private RoleRepo roleRepo;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

      String token = request.getHeader("Authorization");

      if(token == null || token.isEmpty() || !token.startsWith("Bearer")){
            filterChain.doFilter(request,response); // forward to next chain without and process
      }
      else {

        String pureToken = token.split(" ")[1].trim();
          if(!(jwtUtil.isValid(pureToken))){
              filterChain.doFilter(request,response);
              return ;
          }
          else {
              String username = jwtUtil.getUserName(pureToken);
              User userFatch = userRepo.findByNameOrEmail(username, username);


              if (userFatch == null) {
                  filterChain.doFilter(request, response);
                  return;
              }
              else{
                  List<Roles> rolesList = roleRepo.findAll();
                     Set<String> userRoles = new HashSet<>();

                     for(Roles role : rolesList){
                     for(User user :role.getUsers()){

                if(user.getId() == userFatch.getId()){
                    userRoles.add(role.getRole());
                }
            }
                     }

                    Set<GrantedAuthority> grantedAuthorities = userRoles.stream()
                        .map((roles)-> new SimpleGrantedAuthority(roles))
                        .collect(Collectors.toSet());

                  UsernamePasswordAuthenticationToken AuthenticationToken = new UsernamePasswordAuthenticationToken(
                                            userFatch.getName(),userFatch.getPassword(),grantedAuthorities);

                  SecurityContextHolder.getContext().setAuthentication(AuthenticationToken);

                  filterChain.doFilter(request, response);
              }
          }
      }

    }
}
