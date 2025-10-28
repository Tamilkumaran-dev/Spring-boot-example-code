package com.example.SpringSecurity.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SpringSecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {

        httpSecurity
                .csrf().disable()
                .authorizeHttpRequests(
                        (authorise)->{
                            authorise.requestMatchers(HttpMethod.POST,"/Login").permitAll();
                            authorise.requestMatchers(HttpMethod.POST,"/signup").permitAll();
                            authorise.requestMatchers(HttpMethod.GET,"/admin/**").hasRole("ADMIN");
                            authorise.requestMatchers(HttpMethod.POST,"/admin/**").hasRole("ADMIN");
                            authorise.requestMatchers(HttpMethod.PUT,"/admin/**").hasRole("ADMIN");
                            authorise.requestMatchers(HttpMethod.GET,"/**").hasAnyRole("USER","ADMIN");
                        }).httpBasic(Customizer.withDefaults());

        return httpSecurity.build();
    }


    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }


//    @Bean
//    public UserDetailsService userDetailsService(){
//        UserDetails Tamil = User.builder().username("Tamil").password(passwordEncoder().encode("Tamil")).roles("ADMIN").build();
//        UserDetails Kumaran = User.builder().username("Kumaran").password(passwordEncoder().encode("Tamil")).roles("USER").build();
//        return new InMemoryUserDetailsManager(Tamil,Kumaran);
//    }


}
