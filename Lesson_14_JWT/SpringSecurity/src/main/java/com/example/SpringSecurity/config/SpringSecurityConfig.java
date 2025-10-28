package com.example.SpringSecurity.config;

import com.example.SpringSecurity.security.JwtFilter;
import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@AllArgsConstructor
public class SpringSecurityConfig {

    private JwtFilter jwtFilter;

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

        httpSecurity.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return httpSecurity.build();
    }


    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }


}
