package com.bdev.users_ms;

import com.bdev.users_ms.repository.UserRepo;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

import java.util.List;

@Configuration
public class DataSeeder {
    @Bean
    public CommandLineRunner init(UserRepo userRepo) throws Exception {
        return args -> {
            if (userRepo.count() == 0) {
                List<UserEntity> users = List.of(
                        new UserEntity(null, "john_doe", "john.doe@example.com"),
                        new UserEntity(null, "jane_smith", "jane.smith@example.com"),
                        new UserEntity(null, "alice_johnson", "alice.johnson@example.com")
                );
                userRepo.saveAllAndFlush(users);
            } else {
                System.out.println("Users already exist in the database. Skipping seeding.");
            }
        };
    }
}
