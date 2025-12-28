package com.example.onlineeducationplatform.mapper;

import com.example.onlineeducationplatform.model.Comment;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface CommentMapper {
    // 新增评论
    int insertComment(Comment comment);
    // 根据用户ID查询评论
    List<Comment> selectCommentsByUserId(Integer userId);
    // 查询所有评论（管理员/教师查看）
    List<Comment> selectAllComments();
}