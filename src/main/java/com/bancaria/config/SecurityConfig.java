package com.bancaria.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@Profile({"dev", "test"})
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public UserDetailsService userDetailsService(
        PasswordEncoder passwordEncoder,
        @Value("${bank.security.user-password}") String userPassword,
        @Value("${bank.security.admin-password}") String adminPassword) {

        UserDetails usuario = User.builder()
                .username("usuario")
                .password(passwordEncoder.encode(userPassword))
                .roles("USER")
                .build();

        UserDetails administrador = User.builder()
                .username("admin")
                .password(passwordEncoder.encode(adminPassword))
                .roles("ADMIN")
                .build();

        return new InMemoryUserDetailsManager(usuario, administrador);
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {

        http
                .csrf().disable()

                .sessionManagement()
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                .and()

                .authorizeRequests()
                .antMatchers(
                        HttpMethod.GET,
                        "/cuentas",
                        "/cuentas/**")
                .hasAnyRole("USER", "ADMIN")

                .antMatchers(
                        "/cuentas",
                        "/cuentas/**")
                .hasAnyRole("ADMIN")

                .antMatchers(
                        HttpMethod.GET,
                        "/transferencias",
                        "/transferencias/**")
                .hasAnyRole("USER", "ADMIN")

                .antMatchers(
                        HttpMethod.POST,
                        "/transferencias")
                .hasAnyRole("USER", "ADMIN")

                .antMatchers("/batch/**").hasRole("ADMIN")

                .anyRequest()
                .denyAll()

                .and()
                .httpBasic();

        return http.build();
    }
}
