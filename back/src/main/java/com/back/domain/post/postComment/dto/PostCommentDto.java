package com.back.domain.post.postComment.dto;

import com.back.domain.post.postComment.entity.PostComment;

import java.time.LocalDateTime;

public class PostCommentDto {
    public final int id;
    public final LocalDateTime createDate;
    public final LocalDateTime modifyDate;
    public final int authorId;
    public final String authorName;
    public final int postId;
    public final String content;

    public PostCommentDto(PostComment postComment) {
        this.id = postComment.getId();
        this.createDate = postComment.getCreateDate();
        this.modifyDate = postComment.getModifyDate();
        this.authorId = postComment.getAuthor().getId();
        this.authorName = postComment.getAuthor().getName();
        this.postId = postComment.getPost().getId();
        this.content = postComment.getContent();
    }
}
