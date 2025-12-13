package duy.book.ch9ex1.security;

import jakarta.servlet.Filter;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;

@Configuration
public class SecurityConfig {
    @Qualifier("requestValidationFilter")
    private final Filter requestValidationFilter;

    @Qualifier("authenticationLoggingFilter")
    private final Filter authenticationLoggingFilter;

    public SecurityConfig(Filter requestValidationFilter, Filter authenticationLoggingFilter) {
        this.requestValidationFilter = requestValidationFilter;
        this.authenticationLoggingFilter = authenticationLoggingFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.addFilterBefore(requestValidationFilter, BasicAuthenticationFilter.class)
                .addFilterAfter(authenticationLoggingFilter, BasicAuthenticationFilter.class)
                .authorizeHttpRequests(auth -> auth.anyRequest().permitAll());

        return http.build();
    }
}
