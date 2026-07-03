package com.bdev.post_ms;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PostDTO {
    private Long idPost;
    private String title;
    private String content;
    private Long user_id;
}
