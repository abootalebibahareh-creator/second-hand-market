package com.secondhand.backend.config;

import com.secondhand.backend.security.JwtAuthenticationFilter;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration // این کلاس تنظیمات برنامه رو مشخص می کند و spring  هنگام شروع برنامه این کلاس رو می خونه
@EnableWebSecurity//سیستم امنیتی وب را فعال کن و از تنظیماتی که در این کلاس می نویسم استفاده کن
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    //constructor
    public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter){
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())

                // چون Session نداریم، Spring نباید Session بسازد
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )

                //تعیین دسترسی URLها
                .authorizeHttpRequests(auth -> auth
                        // فایل‌های آپلود شده بدون لاگین قابل دسترسی هستند
                        .requestMatchers("/uploads/**").permitAll()

                        // ثبت‌نام و ورود بدون لاگین
                        .requestMatchers("/auth/login", "/auth/register").permitAll()

                        // فقط ادمین
                        .requestMatchers("/admin/**").hasRole("ADMIN")

                        // بقیه درخواست‌ها نیاز به لاگین دارند
                        .anyRequest().authenticated()
                )

                .exceptionHandling(exception -> exception
                        .authenticationEntryPoint((request, response, authException) -> {
                            System.out.println("=== AuthenticationEntryPoint ===");
                            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                            response.getWriter().write("Unauthorized");
                        })
                        .accessDeniedHandler((request, response, accessDeniedException) -> {
                            System.out.println("=== AccessDeniedHandler ===");
                            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
                            response.getWriter().write("Forbidden");
                        })
                )

                // قبل از فیلتر پیش‌فرض Spring، فیلتر JWT ما اجرا شود
                .addFilterBefore(
                        jwtAuthenticationFilter,UsernamePasswordAuthenticationFilter.class
                );
        return http.build();
    }

}
