package com.example.onlineeducationplatform.service.impl;

import com.example.onlineeducationplatform.mapper.CommentMapper;
import com.example.onlineeducationplatform.model.Comment;
import com.example.onlineeducationplatform.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CommentServiceImpl implements CommentService {

    @Autowired
    private CommentMapper commentMapper;

    // 发布评论
    @Override
    public String addComment(Comment comment) {
        if (comment.getContent() == null || comment.getContent().trim().isEmpty()) {
            return "评论内容不能为空";
        }
        int result = commentMapper.insertComment(comment);
        return result > 0 ? "评论发布成功" : "评论发布失败";
    }

    // 根据用户ID查评论
    @Override
    public List<Comment> getCommentsByUserId(Integer userId) {
        return commentMapper.selectCommentsByUserId(userId);
    }

    // 查询所有评论
    @Override
    public List<Comment> getAllComments() {
        return commentMapper.selectAllComments();
    }
}