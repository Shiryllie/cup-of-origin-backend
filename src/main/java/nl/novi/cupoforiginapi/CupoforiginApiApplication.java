package nl.novi.cupoforiginapi;

import nl.novi.cupoforiginapi.repository.UserRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CupoforiginApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(CupoforiginApiApplication.class, args);
    }

    @Bean
    CommandLineRunner run(UserRepository userRepository) {
        return args -> {
            userRepository.findAll().forEach(System.out::println);
        };
    }
}