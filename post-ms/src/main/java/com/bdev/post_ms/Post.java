package com.bdev.post_ms;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Post {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long idPost;
    @Column(length = 50)
    private String title;
    @Column(length = 255)
    private String content;
    @Column(name = "user_id")
    private Long userId;
}
