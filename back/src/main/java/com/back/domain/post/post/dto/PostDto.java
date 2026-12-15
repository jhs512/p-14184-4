package com.back.domain.post.post.dto;

import com.back.domain.post.post.entity.Post;

import java.time.LocalDateTime;

public class PostDto {
    public final int id;
    public final LocalDateTime createDate;
    public final LocalDateTime modifyDate;
    public final int authorId;
    public final String authorName;
    public final String title;

    public PostDto(Post post) {
        this.id = post.getId();
        this.createDate = post.getCreateDate();
        this.modifyDate = post.getModifyDate();
        this.authorId = post.getAuthor().getId();
        this.authorName = post.getAuthor().getName();
        this.title = post.getTitle();
    }
}
