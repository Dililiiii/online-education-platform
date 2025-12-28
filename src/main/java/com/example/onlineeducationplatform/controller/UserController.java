package com.example.onlineeducationplatform.controller;

import com.example.onlineeducationplatform.model.User;
import com.example.onlineeducationplatform.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.List;

@Controller
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    // 1. 登录页面跳转
    @GetMapping("/login")
    public String toLogin() {
        return "login"; // 对应/WEB-INF/views/login.jsp
    }

    // 2. 登录接口
    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        HttpSession session,
                        Model model) {
        User user = userService.login(username, password);
        if (user == null) {
            model.addAttribute("error", "用户名或密码错误");
            return "login";
        }
        // 登录成功：将用户信息存入Session
        session.setAttribute("loginUser", user);
        return "redirect:/user/index"; // 跳转到首页
    }

    // 3. 注册页面跳转
    @GetMapping("/register")
    public String toRegister() {
        return "register"; // 对应/WEB-INF/views/register.jsp
    }

    // 4. 注册接口
    @PostMapping("/register")
    public String register(User user, Model model) {
        String result = userService.register(user);
        if ("注册成功".equals(result)) {
            return "redirect:/user/login"; // 注册成功跳登录
        }
        model.addAttribute("error", result);
        return "register";
    }

    // 5. 首页（展示用户信息）
    @GetMapping("/index")
    public String index(HttpSession session, Model model) {
        User loginUser = (User) session.getAttribute("loginUser");
        if (loginUser == null) {
            return "redirect:/user/login"; // 未登录跳登录
        }
        model.addAttribute("user", loginUser);
        // 管理员/教师可查看所有用户，学生仅看自己
        if ("admin".equals(loginUser.getRole()) || "teacher".equals(loginUser.getRole())) {
            List<User> userList = userService.getUsersByRole("student");
            model.addAttribute("userList", userList);
        }
        return "index"; // 对应/WEB-INF/views/index.jsp
    }

    // 6. 新增用户（仅教师/管理员）
    @PostMapping("/add")
    @ResponseBody
    public String addUser(@RequestBody User user, HttpSession session) {
        User loginUser = (User) session.getAttribute("loginUser");
        if (loginUser == null) {
            return "请先登录";
        }
        return userService.addUser(user, loginUser.getRole());
    }

    // 7. 更新用户（仅教师/管理员）
    @PutMapping("/update")
    @ResponseBody
    public String updateUser(@RequestBody User user, HttpSession session) {
        User loginUser = (User) session.getAttribute("loginUser");
        if (loginUser == null) {
            return "请先登录";
        }
        return userService.updateUser(user, loginUser.getRole());
    }

    // 8. 删除用户（仅教师/管理员）
    @DeleteMapping("/{id}")
    @ResponseBody
    public String deleteUser(@PathVariable Integer id, HttpSession session) {
        User loginUser = (User) session.getAttribute("loginUser");
        if (loginUser == null) {
            return "请先登录";
        }
        return userService.deleteUser(id, loginUser.getRole());
    }

    // 9. 退出登录
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate(); // 清空Session
        return "redirect:/user/login";
    }
}