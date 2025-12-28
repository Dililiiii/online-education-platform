package com.example.onlineeducationplatform.service;

import com.example.onlineeducationplatform.model.Comment;
import java.util.List;

public interface CommentService {
    // 发布评论
    String addComment(Comment comment);
    // 根据用户ID查评论
    List<Comment> getCommentsByUserId(Integer userId);
    // 查询所有评论
    List<Comment> getAllComments();
}