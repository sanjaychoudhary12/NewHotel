package com.Transylvania.Hotel.config;


import com.Transylvania.Hotel.security.JwtFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    private final JwtFilter jwtFilter;

    public SecurityConfig(JwtFilter jwtFilter) {
        this.jwtFilter = jwtFilter;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .formLogin(form -> form.disable())
                .httpBasic(basic -> basic.disable())
                .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )
                .authorizeHttpRequests(auth -> auth
                        // Public routes
                        .requestMatchers(
                                "/auth/**",
                                "/swagger-ui/**",
                                "/swagger-ui.html",
                                "/api-docs/**",
                                "/actuator/**",
                                "/h2-console/**"
                        ).permitAll()
                        // Admin only
                        .requestMatchers("/admin/**").hasRole("ADMIN")
                        .requestMatchers("/users/**").hasRole("ADMIN")
                        // Authenticated users
                        .anyRequest().authenticated()
                )
                .headers(headers -> headers
                        .frameOptions(frame -> frame.disable())
                )
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }
}


//        **Your new folder structure:**
//        ```
//security/
//        ├── JwtUtil.java     ✅ new
//        └── JwtFilter.java   ✅ new
//
//dto/
//        ├── AuthRequest.java  ✅ new
//        └── AuthResponse.java ✅ new
//
//service/
//        └── AuthService.java  ✅ new
//
//controller/
//        └── AuthController.java ✅ new
//
//entity/
//        ├── User.java         ✅ updated
// └── UserRole.java     ✅ new
//        ```
//
//        ---
//
//        **Test flow in Postman/Swagger:**
//        ```
//        1. POST /auth/register?name=John&email=john@gmail.com
//                       &username=john&password=1234
//        → returns token
//
//2. POST /auth/login
//Body: { "username": "john", "password": "1234" }
//        → returns token
//
//3. GET /rooms
//Header: Authorization: Bearer <token>
//   → returns rooms ✅
//
//        4. GET /users   (ADMIN only)
//Header: Authorization: Bearer <token from GUEST>
//        → 403 Forbidden ✅


