package com.example.SpringSecuritylearn.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.parameters.P;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

import java.security.PublicKey;

@Configuration
@EnableWebSecurity
public class configursecurity {
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) {
        http.authorizeHttpRequests(auth->
                 auth.requestMatchers("/view/home").permitAll()
                         .requestMatchers("/view/login").permitAll()
                         .requestMatchers("/view/signup","/api/signup").permitAll()
                    .anyRequest().authenticated())
                .csrf(csrf->csrf.disable())
                .formLogin(login->
                    login//.loginPage("/view/home")
                        .loginProcessingUrl("/login")
                            .defaultSuccessUrl("/api/user",true)
                            .permitAll())
                .logout(logout->
                        logout.logoutSuccessUrl("/view/home"));
        return http.build();
    }
//    @Bean
//    public UserDetailsService userDetailsService(){
//     UserDetails user=User.withUsername("rocky")
//                .password(passwordEncoder().encode("2005"))
//                .build();
//        return new InMemoryUserDetailsManager(user);
//    }
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
