package com.example.bai3;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

// Lớp cấu hình bảo mật cho ứng dụng
@Configuration
public class SecurityConfig {
    
    // Định nghĩa chuỗi bộ lọc bảo mật (SecurityFilterChain)
    // Đây là cách Spring Security 6+ cấu hình bảo mật
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // Cấu hình phân quyền truy cập cho các endpoint
            .authorizeHttpRequests(authorize -> authorize
                // Cho phép mọi người truy cập trang chủ "/" mà không cần đăng nhập
                .requestMatchers("/").permitAll()
                // Tất cả các endpoint khác yêu cầu phải đăng nhập
                .anyRequest().authenticated()
            )
            // Cấu hình form đăng nhập mặc định của Spring Security
            .formLogin(formLogin -> formLogin
                .permitAll() // Cho phép tất cả truy cập trang login
            )
            // Cấu hình đăng xuất
            .logout(logout -> logout
                .permitAll() // Cho phép tất cả truy cập endpoint logout
            );
        
        return http.build();
    }
}
