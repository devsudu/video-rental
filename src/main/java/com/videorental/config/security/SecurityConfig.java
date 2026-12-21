package com.videorental.config.security;

import com.videorental.services.UserService;

import org.springframework.http.HttpMethod;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;

import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.core.userdetails.UserDetailsService;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfig{
    @Autowired
    private UserService userService;

    @Bean
    SecurityFilterChain SecurityFilterChain(HttpSecurity httpSecurity) throws Exception {
        httpSecurity.csrf(csrf -> csrf.disable());
        
        httpSecurity.authenticationProvider(authenticationProvider());

        httpSecurity.authorizeHttpRequests(auth -> auth
                // .antMatchers("/login", "/register", "/api/v1/user").permitAll()
                // .antMatchers(HttpMethod.PATCH, "/api/v1/video/**").hasRole("ADMIN")
                // .antMatchers(HttpMethod.POST, "/api/v1/video/**").permitAll()
                // .antMatchers(HttpMethod.GET, "/api/v1/video/**").permitAll()
                // .anyRequest().authenticated());
                .antMatchers("/api/v1/user").permitAll()
                .antMatchers(HttpMethod.GET, "/api/v1/video/**").permitAll()
                // .antMatchers(HttpMethod.POST, "/api/v1/video/**").hasRole("ADMIN")
                .antMatchers(HttpMethod.PATCH, "/api/v1/video/**").hasRole("ADMIN")
                .antMatchers(HttpMethod.DELETE, "/api/v1/video/**").hasRole("ADMIN")
                .anyRequest().authenticated());

        httpSecurity.httpBasic(Customizer.withDefaults());

        return httpSecurity.build();
    }

    @Bean
    AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
        return configuration.getAuthenticationManager();
    }

    @Bean
    AuthenticationProvider authenticationProvider(){
        DaoAuthenticationProvider authenticationProvider = new DaoAuthenticationProvider();
        authenticationProvider.setUserDetailsService(userService);
        authenticationProvider.setPasswordEncoder(passwordEncoder());
        return authenticationProvider;
    }

    @Bean
    PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }
}