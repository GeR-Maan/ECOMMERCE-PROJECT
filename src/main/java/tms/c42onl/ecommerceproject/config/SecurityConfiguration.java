package tms.c42onl.ecommerceproject.config;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.AccessDeniedHandler;
import tools.jackson.databind.ObjectMapper;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration {

    @Autowired
    private ObjectMapper objectMapper;

    //Доработать с TMS-38,37
    @Bean
    public SecurityFilterChain configure(HttpSecurity httpSecurity) {
        return httpSecurity
                .authorizeHttpRequests(a -> a
                        .requestMatchers("/", "/account/reg")
                        .permitAll()
                        .requestMatchers(HttpMethod.POST, "/account/delete")
                        .authenticated()
                        .requestMatchers(HttpMethod.GET, "/account")
                        .authenticated()
                        .requestMatchers("/cart", "/cart/**")
                        .authenticated())
                .formLogin(l -> l
                        .loginPage("/login")
                        .defaultSuccessUrl("/account")
                        .permitAll())
                .logout(l -> l
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/login")
                        .permitAll())
                .exceptionHandling(e ->
                        e.accessDeniedHandler(accessDeniedHandler()))
                .build();
    }

    @Bean
    public AccessDeniedHandler accessDeniedHandler(){
        return (request, response, accessDeniedException) ->
        {
            Error error = new Error(
                    HttpServletResponse.SC_FORBIDDEN,
                    "FORBIDDEN",
                    accessDeniedException.getMessage());
            response.setContentType("application/json");
            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
            objectMapper.writeValue(response.getOutputStream(), error);
        };
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    public record Error(Integer status, String error, String message) {
    }
}
