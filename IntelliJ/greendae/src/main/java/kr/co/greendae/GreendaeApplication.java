package kr.co.greendae;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing
@SpringBootApplication
public class GreendaeApplication {

    public static void main(String[] args) {
        SpringApplication.run(GreendaeApplication.class, args);
    }

}
