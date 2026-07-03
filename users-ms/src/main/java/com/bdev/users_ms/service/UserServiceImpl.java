package com.bdev.users_ms.service;

import com.bdev.users_ms.UserEntity;
import com.bdev.users_ms.dto.GetPostDTO;
import com.bdev.users_ms.dto.UserDTO;
import com.bdev.users_ms.repository.ApiPost;
import com.bdev.users_ms.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private ApiPost apiPost;
    @Autowired
    private UserRepo userRepo;

    @Override
    public UserDTO getUserPosts(Long userId) {
        UserEntity userEntity = userRepo.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        List<GetPostDTO> posts = apiPost.getPostsByUserId(userId);
        return new UserDTO(userEntity.getIdUser(), userEntity.getUsername(), userEntity.getEmail(), posts);
    }
}
