package com.secondhand.backend.security;


import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final CustomUserDetailsService customUserDetailsService;

    //constructor
    public JwtAuthenticationFilter(JwtService jwtService , CustomUserDetailsService customUserDetailsService){
        this.jwtService = jwtService;
        this.customUserDetailsService = customUserDetailsService;
    }

    @Override
    /*
    ورودی ها به ترتیب
    اطلاعات ارسال شده به فرانت اند
    اطلاعاتی که نیاز به برگرداندن آنها داریم
    مسئول ادامه دادن مسیر فیلتر هها
     */
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException  {

        System.out.println("REQUEST URI = " + request.getRequestURI());
        System.out.println("AUTH HEADER = " + request.getHeader("Authorization"));

        if (request.getRequestURI().startsWith("/uploads/")) {
            filterChain.doFilter(request, response);
            return;
        }

        try {

            String authHeader = request.getHeader("Authorization");// وقتی فرانت اند درخواست می فرستد دو بخش دارد یک بادی ویکی هدر که داحل هدر اطلاعات خود پیام است

            if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                filterChain.doFilter(request, response);
                return;
            }

            String jwt = authHeader.substring(7); // حذف Bearer
            String username = jwtService.extractUsername(jwt);
            UserDetails userDetails = customUserDetailsService.loadUserByUsername(username);

            if (!jwtService.isTokenValid(jwt, userDetails)) {
                throw new JwtException("Invalid token");
            }

            //(username , password ,Authorities)
            UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());

            SecurityContextHolder.getContext().setAuthentication(authenticationToken);

        }catch (JwtException | IllegalArgumentException ex){
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED); //401
            return;
        }
        filterChain.doFilter(request , response);// درخواست بره برای کنترلر ، کار من با فیلتر تمام شد درخواست را بفرست به بعدی
    }
}
