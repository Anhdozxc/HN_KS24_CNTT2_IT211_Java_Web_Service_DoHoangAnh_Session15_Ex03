package com.example.bai3;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

// Lớp cấu hình xác thực người dùng
@Configuration
public class WebSecurityConfig {
    
    // Tạo UserDetailsService để quản lý thông tin người dùng
    // Ở đây dùng InMemoryUserDetailsManager - lưu user trong bộ nhớ (không dùng database)
    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder) {
        // Tạo tài khoản admin với mật khẩu password123
        UserDetails admin = User.builder()
            .username("admin") // Tên đăng nhập
            .password(passwordEncoder.encode("password123")) // Mật khẩu đã mã hóa
            .roles("ADMIN") // Vai trò admin
            .build();
        
        // Trả về InMemoryUserDetailsManager chứa danh sách user
        return new InMemoryUserDetailsManager(admin);
    }
    
    // Tạo PasswordEncoder để mã hóa mật khẩu
    // Dùng NoOpPasswordEncoder cho đơn giản (không mã hóa - chỉ dùng cho học tập)
    // Trong thực tế nên dùng BCryptPasswordEncoder để bảo mật hơn
    @Bean
    public PasswordEncoder passwordEncoder() {
        return NoOpPasswordEncoder.getInstance();
    }
}
