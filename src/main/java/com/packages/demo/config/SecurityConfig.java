package com.packages.demo.config;

import com.packages.demo.annotation.JavaAnnotationInfo;
import com.packages.demo.libs.filter.JWTFilter;
import com.packages.demo.service.TokenService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;
import org.springframework.security.web.util.matcher.OrRequestMatcher;
import org.springframework.security.web.util.matcher.RequestMatcher;
import org.springframework.util.Assert;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/*
 * Chỉ những class nào vừa có @Configuration và chứa @Bean SecurityFilterChain
 * thì mới được Spring xem là config bảo mật, xây dựng filter chain
 */
@JavaAnnotationInfo(
        name = "Configuration",
        action = "đánh dấu class này là một Spring configuration class")
@Configuration

@JavaAnnotationInfo(
        name = "EnableWebSecurity",
        action = "bật module bảo mật web và Spring scan class này để xây dựng SecurityFilterChain.")
@EnableWebSecurity

@JavaAnnotationInfo(
        name = "EnableMethodSecurity",
        action = "bật cơ chế method-level security (@PreAuthorize,... )).")
@EnableMethodSecurity

@AllArgsConstructor
/*
 * The overall configuration of Spring Security
 * can be achieved in the { filterChain() } method
 * defined in the { SecurityConfiguration } class:
 */
public class SecurityConfig {
    private final TokenService tokenService;
    @JavaAnnotationInfo(
            name = "@Bean SecurityFilterChain",
            action = "Chỉ cần trả về đúng kiểu bean (SecurityFilterChain)" +
                    "thì Spring Security sẽ nhận diện và dùng nó để bảo vệ request.")
    @Bean
    public SecurityFilterChain filterChain(final HttpSecurity http) throws Exception {
        http
                .csrf().disable()  // loại bỏ CsrfFilter.
                .cors()  // đăng ký CorsFilter.
                .and()  // quay trở lại HttpSecurity chính

                // authorization rule – quyết định request nào được phép, request nào phải auth.
                .authorizeHttpRequests((authz) -> authz.requestMatchers(
                        "/v3/api-docs/**",
                        "/swagger",
                        "/swagger/**",
                        "/swagger-ui/**").authenticated()
                    .requestMatchers("/**").permitAll()
                        /*
                         * mọi request đều phải có một { Authentication } hợp lệ trong { SecurityContextHolder } thì mới qua được filter chain.
                         * Nếu không, Spring sẽ chặn và trả về 401.
                         */
                    .anyRequest().authenticated())

                .httpBasic()  // thêm BasicAuthenticationFilter
                .and()
                // chèn custom Jwt Filter sau BasicAuthenticationFilter.

                .addFilterAfter(new JWTFilter(tokenService), BasicAuthenticationFilter.class)
                .logout();   // thêm LogoutFilter

        return http.build();
    }

}
