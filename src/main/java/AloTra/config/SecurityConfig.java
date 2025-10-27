package AloTra.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(authorize -> authorize
                // Cho phép tất cả các yêu cầu đến các thư mục assets và vendor
                .requestMatchers("/assets/**", "/vendor/**").permitAll()
                
                // Cho phép truy cập trang chủ, đăng nhập, đăng ký mà không cần đăng nhập
                .requestMatchers("/", "/alotra", "/alotra/login", "/alotra/register").permitAll()
                
                // Tất cả các yêu cầu khác đều cần phải xác thực (đăng nhập)
                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                .loginPage("/alotra/login") // Trang đăng nhập của bạn
                .loginProcessingUrl("/login-process") // URL xử lý đăng nhập
                .defaultSuccessUrl("/user/home", true) // Trang sau khi đăng nhập thành công
                .permitAll()
            )
            .logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/alotra/login?logout")
                .permitAll()
            );

        return http.build();
    }
}