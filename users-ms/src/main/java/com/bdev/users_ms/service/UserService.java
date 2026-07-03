package com.bdev.users_ms.service;

import com.bdev.users_ms.dto.GetPostDTO;
import com.bdev.users_ms.dto.UserDTO;

import java.util.List;

public interface UserService {
    UserDTO getUserPosts(Long userId);
}
