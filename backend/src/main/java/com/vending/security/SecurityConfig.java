package com.vending.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.client.RestTemplate;

import com.vending.security.JwtAuthenticationFilter;
import com.vending.service.UserDetailsServiceImpl;

import java.util.Arrays;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfig {
    
    @Autowired
    private UserDetailsServiceImpl userDetailsService;
    
    @Autowired
    private JwtAuthenticationFilter jwtAuthenticationFilter;
    
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
    
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
    
    @Bean
    public DaoAuthenticationProvider authenticationProvider() {
    DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
         authProvider.setUserDetailsService(userDetailsService);
         authProvider.setPasswordEncoder(passwordEncoder());
         return authProvider;
     }
    
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.cors().and().csrf().disable()
            .sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            .and()
            // .authorizeHttpRequests(authz -> authz
            //     .requestMatchers("/api/v1/auth/**").permitAll()
            //     .requestMatchers("/api/v1/auth/login").permitAll()
            //     .requestMatchers("/guest/**").permitAll()
            //     .requestMatchers("/api/v1/health").permitAll()
            //     .requestMatchers("/api/v1/dashboard/**").permitAll()
            //     //.anyRequest().permitAll()
            //     .anyRequest().authenticated()

            // )
//             .authenticationProvider(authenticationProvider())

//             .authorizeHttpRequests(authz -> authz
//             .requestMatchers("/api/v1/guest/**").permitAll()
//             .requestMatchers("/guest/**").permitAll()

//             .requestMatchers("/api/v1/auth/**").permitAll()
//             //.requestMatchers("/api/v1/dashboard/**").permitAll()

//             .requestMatchers("/dashboard/**").permitAll()
//              .requestMatchers("/auth/**").permitAll()
//              .requestMatchers("/guest/**").permitAll()
//              .requestMatchers("/cart/**").permitAll()
//              .requestMatchers("/api/v1/orders/**").permitAll()
// )

             

 
//             .requestMatchers("/api/v1/auth/logout").authenticated()

//             .anyRequest().authenticated()
.authorizeHttpRequests(authz -> authz
    .requestMatchers("/api/v1/guest/**").permitAll()
    .requestMatchers("/api/v1/auth/**").permitAll()
    .requestMatchers("/dashboard/**").permitAll()
    .requestMatchers("/auth/**").permitAll()
    .requestMatchers("/guest/**").permitAll()
    .requestMatchers("/cart/**").permitAll()
    .requestMatchers("/api/v1/orders/**").permitAll()
    .requestMatchers("/api/v1/auth/logout").authenticated()
    .anyRequest().permitAll()
)



            .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
        
        return http.build();
    }
    
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOriginPatterns(Arrays.asList("http://localhost:4200"));
        configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        configuration.setAllowedHeaders(Arrays.asList("*"));
        configuration.setAllowCredentials(true);
        
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }
}
