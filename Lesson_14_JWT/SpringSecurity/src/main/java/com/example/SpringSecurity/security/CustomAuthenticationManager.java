package com.example.SpringSecurity.security;

import com.example.SpringSecurity.entity.Roles;
import com.example.SpringSecurity.entity.User;
import com.example.SpringSecurity.repository.RoleRepo;
import com.example.SpringSecurity.repository.UserRepo;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;


@Service
@AllArgsConstructor
public class CustomAuthenticationManager implements AuthenticationManager {

    private UserRepo userRepo;
    private PasswordEncoder passwordEncoder;
    private RoleRepo roleRepo;
    public Set<String> userRoles;
    public Set<GrantedAuthority> grantedAuthorities;


    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {

        String username = authentication.getName();
        String password = authentication.getCredentials().toString();



        if(isValid(username,password)){
            return new UsernamePasswordAuthenticationToken(username,password,grantedAuthorities);
        }
        else {
            throw new AuthenticationException("The user details are incurrect") {
            };
        }

    }

    private boolean isValid(String username, String password) {
        User userFatch = userRepo.findByNameOrEmail(username,username);

        if(userFatch!=null){

        List<Roles> rolesList = roleRepo.findAll();
        userRoles = new HashSet<>();
        for(Roles role : rolesList){
            for(User user :role.getUsers()){

                if(user.getId() == userFatch.getId()){
                    userRoles.add(role.getRole());
                    System.out.printf(role.getRole());
                }
            }
       }
        grantedAuthorities = userRoles.stream()
                        .map((roles)-> new SimpleGrantedAuthority(roles))
                .collect(Collectors.toSet());


            return passwordEncoder.matches(password, userFatch.getPassword());
        }
        else {
            return false;
        }

    }
}
