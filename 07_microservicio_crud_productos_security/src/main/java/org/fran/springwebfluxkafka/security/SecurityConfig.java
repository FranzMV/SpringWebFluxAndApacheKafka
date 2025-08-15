package org.fran.springwebfluxkafka.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableReactiveMethodSecurity;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.core.userdetails.MapReactiveUserDetailsService;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.server.SecurityWebFilterChain;

import java.util.List;

@EnableWebFluxSecurity
@EnableReactiveMethodSecurity
@Configuration
public class SecurityConfig {

    /**
     * This method creates a MapReactiveUserDetailsService bean that contains a list of users with their roles.
     * @return MapReactiveUserDetailsService
     * @throws Exception if there is an error creating the user details
     */
    @Bean
    public MapReactiveUserDetailsService userDetailsService()throws Exception{
        List<UserDetails> users = List.of(
                User.withUsername("user1")
                        .password("{noop}user1")
                        .roles("USER")
                        .build(),
                User.withUsername("admin")
                        .password("{noop}admin")
                        .roles("USER","ADMIN")
                        .build(),
                User.withUsername("user2")
                        .password("{noop}user2")
                        .roles("OPERATOR")
                        .build()
        );
        return new MapReactiveUserDetailsService(users);
    }

    /**
     * This method creates a SecurityWebFilterChain bean that defines the security configuration for the application.
     * @param http ServerHttpSecurity
     * @return SecurityWebFilterChain
     * @throws Exception if there is an error creating the security filter chain
     */
    @Bean
    public SecurityWebFilterChain filter (ServerHttpSecurity http) throws Exception{
        http.csrf(ServerHttpSecurity.CsrfSpec::disable)
                .authorizeExchange(exchanges -> exchanges
                        .pathMatchers("/save-product/**").hasAnyRole("ADMIN")
                        .pathMatchers("/delete-product/**").hasAnyRole("ADMIN", "OPERATOR")
                        .pathMatchers("/all-products").authenticated()
                        .anyExchange().permitAll()
                )
                .httpBasic(Customizer.withDefaults());
        return http.build();
    }
}
