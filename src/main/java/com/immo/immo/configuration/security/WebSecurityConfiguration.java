package com.immo.immo.configuration.security;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.authentication.logout.LogoutHandler;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;

import java.util.Collections;

@Configuration
@RequiredArgsConstructor
public class WebSecurityConfiguration {

    private final AuthenticationManager authMgr;
    private final JwtAuthorizationFilter jwtAuthorizationFilter;
    private final WebAuthenticationEntryPoint webAuthenticationEntryPoint;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .exceptionHandling(ex -> ex.authenticationEntryPoint(webAuthenticationEntryPoint))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/auth/login").permitAll()
                        .requestMatchers("/api/auth/me").authenticated()
                        .requestMatchers("/api/annonces/**").permitAll()
                        .requestMatchers("/api/avis/**").permitAll()
                        .requestMatchers("/api/calendrier-tarifs/**").permitAll()
                        .requestMatchers("/api/devises/**").permitAll()
                        .requestMatchers("/api/signalements/**").permitAll()
                        .requestMatchers("/api/verifications/**").permitAll()
                        .requestMatchers("/api/agences/**").permitAll()
                        .requestMatchers("/api/biens/**").permitAll()
                        .requestMatchers("/api/demandes/**").permitAll()
                        .requestMatchers("/api/images-bien/**").permitAll()
                        .requestMatchers("/api/localisations/**").permitAll()
                        .requestMatchers("/api/reservations/**").permitAll()
                        .requestMatchers("/api/visites/**").permitAll()
                        .requestMatchers("/api/conversations/**").permitAll()
                        .requestMatchers("/api/messages/**").permitAll()
                        .requestMatchers("/api/participants-conversation/**").permitAll()
                        .requestMatchers("/api/recherches/**").permitAll()
                        .requestMatchers("/api/favoris/**").permitAll()
                        .requestMatchers("/api/notifications/**").permitAll()
                        .requestMatchers("/api/utilisateurs/**").permitAll()
                        .requestMatchers("/swagger-ui/**", "/v3/api-docs/**").permitAll()
                        .requestMatchers("/all").hasAuthority("AGENT_IMMOBILIER")
                        .anyRequest().authenticated()
                )
                // Ajout des filtres JWT
                .addFilterBefore(jwtAuthenticationFilter(authMgr), UsernamePasswordAuthenticationFilter.class)
                .addFilterBefore(jwtAuthorizationFilter, UsernamePasswordAuthenticationFilter.class)
                // Gestion du logout
                .logout(logout -> logout
                        .logoutUrl("/api/auth/logout")
                        .addLogoutHandler(logoutHandler())
                        .logoutSuccessHandler((request, response, authentication) ->
                                SecurityContextHolder.clearContext()
                        )
                );

        return http.build();
    }

    // Définition d’un LogoutHandler basique
    @Bean
    public LogoutHandler logoutHandler() {
        return new SecurityContextLogoutHandler();
    }

    // CORS global
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        return request -> {
            CorsConfiguration cors = new CorsConfiguration();
            cors.setAllowedOrigins(Collections.singletonList("*"));
            cors.setAllowedMethods(Collections.singletonList("*"));
            cors.setAllowedHeaders(Collections.singletonList("*"));
            cors.setExposedHeaders(Collections.singletonList("Authorization"));
            cors.setAllowCredentials(false);
            cors.setMaxAge(3600L);
            return cors;
        };
    }

    @Bean
    public JwtAuthenticationFilter jwtAuthenticationFilter(AuthenticationManager authMgr) {
        return new JwtAuthenticationFilter(authMgr);
    }

}
