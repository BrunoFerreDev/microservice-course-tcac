package com.bdev.users_ms.repository;

import com.bdev.users_ms.dto.GetPostDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = "post-ms") // Replace with the actual URL of the posts-ms service
public interface ApiPost {

    // Define methods to interact with the posts-ms service here
    @GetMapping("/posts/getByUserId")
    List<GetPostDTO> getPostsByUserId(@RequestParam("") Long userId);
}
