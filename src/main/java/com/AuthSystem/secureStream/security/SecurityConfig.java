package com.AuthSystem.secureStream.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(securedEnabled = true, prePostEnabled = true, jsr250Enabled = true)
public class SecurityConfig {

//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//          http.authorizeHttpRequests(authorizeRequests -> authorizeRequests.anyRequest().authenticated());
//          http.sessionManagement(session->session
//                  .sessionCreationPolicy(SessionCreationPolicy.STATELESS));
//          http.httpBasic(Customizer.withDefaults());
//          return http.build();


        @Bean
        SecurityFilterChain defaultSecurityFilterChain(HttpSecurity http) throws Exception {
            http.authorizeHttpRequests((requests) -> requests.anyRequest().authenticated());
            http.csrf(AbstractHttpConfigurer::disable);
            //http.formLogin(withDefaults());
            http.httpBasic(withDefaults());
            return http.build();
        }

    }

