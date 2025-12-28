package com.example.onlineeducationplatform.controller;

import com.example.onlineeducationplatform.model.Comment;
import com.example.onlineeducationplatform.model.User;
import com.example.onlineeducationplatform.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.servlet.http.HttpSession;
import java.util.List;

@Controller
@RequestMapping("/comment")
public class CommentController {

    @Autowired
    private CommentService commentService;

    // 跳转到评论页面
    @GetMapping("/page")
    public String toCommentPage(HttpSession session, Model model) {
        User loginUser = (User) session.getAttribute("loginUser");
        if (loginUser == null) {
            return "redirect:/user/login"; // 未登录跳登录
        }
        // 查询当前用户的评论
        List<Comment> commentList = commentService.getCommentsByUserId(loginUser.getId());
        model.addAttribute("commentList", commentList);
        return "comment"; // 对应WEB-INF/views/comment.jsp
    }

    // 发布评论
    @PostMapping("/add")
    public String addComment(@RequestParam String content, HttpSession session, Model model) {
        User loginUser = (User) session.getAttribute("loginUser");
        if (loginUser == null) {
            return "redirect:/user/login";
        }
        // 构建评论对象
        Comment comment = new Comment();
        comment.setUserId(loginUser.getId());
        comment.setContent(content);
        comment.setUsername(loginUser.getUsername());
        // 调用Service发布评论
        String result = commentService.addComment(comment);
        // 查询最新评论列表
        List<Comment> commentList = commentService.getCommentsByUserId(loginUser.getId());
        model.addAttribute("commentList", commentList);
        model.addAttribute("msg", result);
        return "comment";
    }

    // 管理员/教师查看所有评论
    @GetMapping("/all")
    public String getAllComments(HttpSession session, Model model) {
        User loginUser = (User) session.getAttribute("loginUser");
        if (loginUser == null) {
            return "redirect:/user/login";
        }
        // 仅管理员/教师可查看所有评论
        if (!"admin".equals(loginUser.getRole()) && !"teacher".equals(loginUser.getRole())) {
            model.addAttribute("msg", "无权限查看所有评论");
            return "comment";
        }
        List<Comment> allComments = commentService.getAllComments();
        model.addAttribute("allComments", allComments);
        return "comment";
    }
}