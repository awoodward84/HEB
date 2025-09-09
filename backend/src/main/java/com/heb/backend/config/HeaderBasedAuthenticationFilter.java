package com.heb.backend.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;
import java.util.Collections;

public class HeaderBasedAuthenticationFilter extends OncePerRequestFilter {

    /**
     *
     * Validates the role from the "X-User-Role" header and sets the authentication in the security context.
     * Sets the security context with a simple authentication token if the role is valid.
     * Token is placed into the SecurityContextHolder for downstream use, making user role available for
     * authorization checks / other parts of application. i.E Pre Authorize annotations can use this.
     */
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        String userRole = request.getHeader("X-User-Role");

        if (userRole != null && (userRole.equalsIgnoreCase("admin") || userRole.equalsIgnoreCase("user"))) {

            SimpleGrantedAuthority authority = new SimpleGrantedAuthority(userRole.toUpperCase());  //Creates Role

            UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(
                    userRole, null, Collections.singletonList(authority)); //Stores Role in security context
            SecurityContextHolder.getContext().setAuthentication(auth);
        }
        filterChain.doFilter(request, response);
    }
}
