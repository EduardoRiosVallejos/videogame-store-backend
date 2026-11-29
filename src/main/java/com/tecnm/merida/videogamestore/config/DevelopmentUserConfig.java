package com.tecnm.merida.videogamestore.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DevelopmentUserConfig {

    @Bean
    public UserDetailsService userDetailsService(
            PasswordEncoder passwordEncoder) {

        UserDetails usuario = User.builder()
                .username("user")
                .password(passwordEncoder.encode("videojuegos123"))
                .roles("USER")
                .build();
        System.out.println("USUARIO DE DESARROLLO CARGADO: " + usuario.getUsername());
        return new InMemoryUserDetailsManager(usuario);
    }
}