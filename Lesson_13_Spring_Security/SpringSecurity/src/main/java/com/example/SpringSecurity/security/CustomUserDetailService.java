package com.example.SpringSecurity.security;

import com.example.SpringSecurity.entity.Roles;
import com.example.SpringSecurity.entity.User;
import com.example.SpringSecurity.repository.RoleRepo;
import com.example.SpringSecurity.repository.UserRepo;
import lombok.AllArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class CustomUserDetailService implements UserDetailsService {

    private UserRepo userRepo;
    private RoleRepo roleRepo;
    @Override
    public UserDetails loadUserByUsername(String usernameOrEmail) throws UsernameNotFoundException {

        User userFatch =  userRepo.findByNameOrEmail(usernameOrEmail, usernameOrEmail);
        System.out.println(userFatch.getName() + userFatch.getEmail());
        List<Roles> rolesList = roleRepo.findAll();
       Set<String> userRoles = new HashSet<>();

        for(Roles role : rolesList){
            System.out.println("from the first for loop" + role.getRole());
            System.out.println(role.getUsers().get(1).getName());
            for(User user :role.getUsers()){

                System.out.println(user.getId());
                System.out.println(userFatch.getId());

                if(user.getId() == userFatch.getId()){
                    userRoles.add(role.getRole());
                    System.out.printf(role.getRole());
                }
            }
       }
        Set<GrantedAuthority> grantedAuthorities = userRoles.stream()
                        .map((roles)-> new SimpleGrantedAuthority(roles))
                .collect(Collectors.toSet());

        return new org.springframework.security.core.userdetails.User(userFatch.getName(),userFatch.getPassword(),grantedAuthorities);
    }
}
