package com.back.domain.post.post.dto;

import com.back.domain.post.post.entity.Post;

public class PostWithContentDto extends PostDto {
    public final String content;

    public PostWithContentDto(Post post) {
        super(post);
        this.content = post.getContent();
    }
}
