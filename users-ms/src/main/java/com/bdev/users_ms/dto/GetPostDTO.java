package com.bdev.users_ms.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class GetPostDTO {
    private Long idPost;
    private String title;
    private String content;
    private Long user_id;
}
