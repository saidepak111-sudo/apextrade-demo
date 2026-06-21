package com.deepak.user.Security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.deepak.user.Service.CustomUserDetailsService;

import lombok.RequiredArgsConstructor;
@RequiredArgsConstructor
@Configuration
@EnableWebSecurity
public class SecurityConfig {
    private final CustomUserDetailsService userDetailsService;
 

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
             http.csrf(csrf->csrf.disable())
                 .authorizeHttpRequests(request->request.requestMatchers("/api/auth/register","/api/auth/login","/eureka").permitAll()
                                                        .anyRequest().authenticated());
       
       return http.build();
    }

  @Bean
  public PasswordEncoder passwordEncoder () {
    return new BCryptPasswordEncoder(11);
  }

  @Bean 
  public AuthenticationProvider authenticationProvider () {
    DaoAuthenticationProvider daoAuthenticationProvider=new DaoAuthenticationProvider(userDetailsService);
    daoAuthenticationProvider.setPasswordEncoder(passwordEncoder());
    return daoAuthenticationProvider;
  }
  @Bean
  public AuthenticationManager  authenticationManager (AuthenticationConfiguration configuration) {
    return configuration.getAuthenticationManager();
  }
}
