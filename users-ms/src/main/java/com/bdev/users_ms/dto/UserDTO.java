package com.bdev.users_ms.dto;

import lombok.*;

import java.util.List;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {
    private Long idUser;
    private String username;
    private String email;
    private List<GetPostDTO> posts;
}
