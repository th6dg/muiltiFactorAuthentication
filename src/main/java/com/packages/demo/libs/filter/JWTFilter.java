package com.packages.demo.libs.filter;

import com.packages.demo.libs.utils.UserDetail;
import com.packages.demo.service.TokenService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import org.springframework.http.HttpHeaders;

@Slf4j
@Component
@AllArgsConstructor
public class JWTFilter extends OncePerRequestFilter {
    private final TokenService tokenService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String authorization = request.getHeader(HttpHeaders.AUTHORIZATION);
        try {
            // Verify and validate token
            String jwtToken = authorization.substring(7);
            UserDetail userDetail = tokenService.verify(jwtToken);
            /*
             * UsernamePasswordAuthenticationToken là một implementation của interface Authentication
             * được dùng để biểu diễn thông tin xác thực (authentication) dựa trên username và password.
             * Tin tưởng claims trong JWT (roles, username, …). Không cần gọi DB nữa.
             * Khi set vào SecurityContextHolder, Spring Security coi user này là authenticated,
             * và bạn có thể dùng @PreAuthorize, @AuthenticationPrincipal, … trong controller.
             */
            Authentication authentication = new UsernamePasswordAuthenticationToken(userDetail, null,userDetail.getAuthorities());
            SecurityContextHolder.getContext().setAuthentication(authentication);
        }
        catch (Exception e){
            log.error(e.getMessage());
        }
        finally {
            // pass to next filter
            filterChain.doFilter(request, response);
        }
    }
}
