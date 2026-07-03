package com.bdev.post_ms;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class DataSedeer {
    @Bean
    public CommandLineRunner init(PostRepo postRepo) throws Exception {
        return args -> {
            if (postRepo.count() == 0) {
                List<Post> users = List.of(
                        new Post(null, "Post 1", "Content of Post 1", 1L),
                        new Post(null, "Post 2", "Content of Post 2", 1L),
                        new Post(null, "Post 3", "Content of Post 3", 1L),
                        new Post(null, "Post 4", "Content of Post 4", 2L),
                        new Post(null, "Post 5", "Content of Post 5", 2L),
                        new Post(null, "Post 6", "Content of Post 6", 2L),
                        new Post(null, "Post 7", "Content of Post 7", 3L),
                        new Post(null, "Post 8", "Content of Post 8", 3L),
                        new Post(null, "Post 9", "Content of Post 9", 3L)
                );
                postRepo.saveAllAndFlush(users);
            } else {
                System.out.println("Users already exist in the database. Skipping seeding.");
            }
        };
    }
}
