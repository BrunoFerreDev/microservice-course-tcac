package com.bdev.post_ms;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/posts")
public class PostController {
    @Value("${server.port}")
    private int serverPort;
    private final PostRepo postRepository;

    public PostController(PostRepo postRepository) {
        this.postRepository = postRepository;
    }

    @GetMapping("/getByUserId")
    public List<PostDTO> getAllPosts(@RequestParam("userId") Long userId) {
        System.out.println("PostController.getAllPosts() called with userId: " + userId + " on port: " + serverPort);
        return postRepository.findByUserId(userId).stream().map(post -> new PostDTO(post.getIdPost(), post.getTitle(), post.getContent(), post.getUserId()))
                .toList();
    }
}
