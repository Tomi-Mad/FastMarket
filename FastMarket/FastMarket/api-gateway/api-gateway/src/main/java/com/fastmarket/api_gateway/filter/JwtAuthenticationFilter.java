package com.fastmarket.api_gateway.filter;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class JwtAuthenticationFilter implements Filter {

    private final String SECRET =
            "fastmarketsecretkeyfastmarketsecretkey";

    @Override
    public void doFilter(ServletRequest request,
                         ServletResponse response,
                         FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req =
                (HttpServletRequest) request;

        HttpServletResponse res =
                (HttpServletResponse) response;

        String path = req.getRequestURI();

        // permitir login
        if (path.contains("/auth/login")) {
            chain.doFilter(request, response);
            return;
        }

        String authHeader =
                req.getHeader("Authorization");

        if (authHeader == null
                || !authHeader.startsWith("Bearer ")) {

            res.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            res.getWriter().write("Token requerido");
            return;
        }

        try {

            String token =
                    authHeader.replace("Bearer ", "");
            System.out.println("HEADER = " + authHeader);
            System.out.println("TOKEN = " + token);

            Jwts.parserBuilder()
                    .setSigningKey(
                            Keys.hmacShaKeyFor(
                                    SECRET.getBytes()
                            )
                    )
                    .build()
                    .parseClaimsJws(token);

            chain.doFilter(request, response);

        } catch (Exception e) {

            res.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            res.getWriter().write("Token inválido");
        }
    }
}