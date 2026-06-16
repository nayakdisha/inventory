package com.example.supplier.Config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.example.supplier.ServiceImpl.CustomerUserDetailsService;

@Configuration
@EnableWebSecurity
public class SecuriteConfig {

    @Autowired
    private CustomerUserDetailsService userDetailsService;

    @Autowired
    private JwtFilter jwtFilter;

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public DaoAuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }

    @Bean
    public AuthenticationManager authenticationManager(DaoAuthenticationProvider provider) {
        return new ProviderManager(provider);
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .headers(headers -> headers.frameOptions(frame -> frame.sameOrigin()))
            .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authorizeHttpRequests(auth -> auth

                // Public - koi bhi
                .requestMatchers("/api/login", "/register", "/css/**", "/js/**", "/*.html").permitAll()

                // USER + ADMIN dono GET kar sakte hain
                .requestMatchers(HttpMethod.GET,
                    "/suppliers", "/suppliers/**",
                    "/categories", "/categories/**",
                    "/items", "/items/**",
                    "/departments", "/departments/**",
                    "/itemtransaction/all", "/itemtransaction/**",
                    "/iteminouts", "/iteminouts/**"
                ).hasAnyRole("ADMIN", "USER")

                // USER sirf yeh ek POST kar sakta hai
                .requestMatchers(HttpMethod.POST, "/iteminouts")
                .hasAnyRole("ADMIN", "USER")

                // Baaki saare POST - sirf ADMIN
                .requestMatchers(HttpMethod.POST,
                    "/suppliers", "/suppliers/**",
                    "/categories", "/categories/**",
                    "/items", "/items/**",
                    "/departments", "/departments/**",
                    "/itemtransaction", "/itemtransaction/**",
                    "/iteminouts/**"   // update/delete sirf ADMIN
                ).hasRole("ADMIN")

                // PUT - sirf ADMIN
                .requestMatchers(HttpMethod.PUT,
                    "/suppliers/**",
                    "/categories/**",
                    "/items/**",
                    "/departments/**",
                    "/itemtransaction/**",
                    "/iteminouts/**"
                ).hasRole("ADMIN")

                // DELETE - sirf ADMIN
                .requestMatchers(HttpMethod.DELETE,
                    "/departments/**",
                    "/iteminouts/**"
                ).hasRole("ADMIN")

                .anyRequest().authenticated()
            )
            .exceptionHandling(ex -> ex
                .authenticationEntryPoint((request, response, authException) -> {
                    response.setStatus(401);
                    response.setContentType("application/json");
                    response.getWriter().write("{\"error\": \"Token missing or invalid\"}");
                })
                .accessDeniedHandler((request, response, accessDeniedException) -> {
                    response.setStatus(403);
                    response.setContentType("application/json");
                    response.getWriter().write("{\"error\": \"Access denied - ADMIN only\"}");
                })
            )
            .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}