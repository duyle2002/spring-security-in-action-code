package duy.book.ch3ex4.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.JdbcUserDetailsManager;

import javax.sql.DataSource;

@Configuration
public class ProjectConfig {
    @Bean
        String getUserByUserNameQuery = "select username, password, enabled from spring.users where username = ?";
        String getAuthoritiesByUserNameQuery = "select username, authority from spring.authorities where username = ?";
        var userDetailsManager = new org.springframework.security.provisioning.JdbcUserDetailsManager(dataSource);
        var userDetailsManager = new JdbcUserDetailsManager(dataSource);
        userDetailsManager.setUsersByUsernameQuery(getUserByUserNameQuery);
        userDetailsManager.setAuthoritiesByUsernameQuery(getAuthoritiesByUserNameQuery);
        return userDetailsManager;
    }

    @Bean
        return new BCryptPasswordEncoder();
        return NoOpPasswordEncoder.getInstance();
    }
}
