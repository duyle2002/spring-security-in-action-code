package duy.book.ch3ex4;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;

@SpringBootApplication
@EnableWebSecurity
public class Ch3Ex4Application {

    public static void main(String[] args) {
        SpringApplication.run(Ch3Ex4Application.class, args);
    }

}
