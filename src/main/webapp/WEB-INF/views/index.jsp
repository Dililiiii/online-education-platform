<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>首页 - 在线教育平台</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/css/common.css">
</head>
<body>
<!-- 顶部导航 -->
<div class="header">
    <div class="container">
        <div class="header-title">在线教育平台</div>
        <div class="header-nav">
            <a href="${pageContext.request.contextPath}/user/index">首页</a>
            <a href="${pageContext.request.contextPath}/user/logout">退出登录</a>
        </div>
    </div>
</div>

<!-- 主体内容 -->
<div class="container">
    <!-- 欢迎区域 -->
    <div class="welcome-area">
        <div class="welcome-title">欢迎你，${user.username}</div>
        <div class="welcome-desc">当前角色：${user.role == 'admin' ? '管理员' : (user.role == 'teacher' ? '教师' : '学生')}</div>
    </div>

    <div style="margin: 20px 0; color: #165DFF; font-size: 16px;">
        进入评论区：<a href="${pageContext.request.contextPath}/comment/page">点击这里</a>
    </div>

    <!-- 仅教师/管理员显示用户管理区域 -->
    <c:if test="${user.role == 'teacher' || user.role == 'admin'}">
        <!-- 新增用户表单 -->
        <div class="card">
            <div class="form-title">新增用户</div>
            <form id="addForm">
                <div class="form-group">
                    <label for="add-username">用户名</label>
                    <input type="text" id="add-username" name="username" required placeholder="请输入用户名">
                </div>
                <div class="form-group">
                    <label for="add-password">密码</label>
                    <input type="password" id="add-password" name="password" required placeholder="请输入密码">
                </div>
                <div class="form-group">
                    <label for="add-email">邮箱</label>
                    <input type="email" id="add-email" name="email" required placeholder="请输入邮箱">
                </div>
                <div class="form-group">
                    <label for="add-role">角色</label>
                    <select id="add-role" name="role">
                        <option value="student">学生</option>
                        <option value="teacher">教师</option>
                        <option value="admin">管理员</option>
                    </select>
                </div>
                <button type="button" class="btn btn-primary" onclick="addUser()">新增</button>
            </form>
        </div>

        <!-- 用户列表 -->
        <div class="table-container">
            <table class="data-table">
                <thead>
                <tr>
                    <th>ID</th>
                    <th>用户名</th>
                    <th>邮箱</th>
                    <th>角色</th>
                    <th>操作</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach items="${userList}" var="u">
                    <tr>
                        <td>${u.id}</td>
                        <td>${u.username}</td>
                        <td>${u.email}</td>
                        <td>${u.role == 'admin' ? '管理员' : (u.role == 'teacher' ? '教师' : '学生')}</td>
                        <td>
                            <a href="javascript:deleteUser(${u.id})" class="btn-operation btn-delete">删除</a>
                        </td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </div>
    </c:if>
</div>

<!-- 底部版权 -->
<div class="footer">
    © 2025 在线教育平台 版权所有
</div>

<script>
    // 新增用户
    function addUser() {
        let username = document.getElementById("add-username").value;
        let password = document.getElementById("add-password").value;
        let email = document.getElementById("add-email").value;
        let role = document.getElementById("add-role").value;

        let user = {username, password, email, role};
        fetch("${pageContext.request.contextPath}/user/add", {
            method: "POST",
            headers: {"Content-Type": "application/json"},
            body: JSON.stringify(user)
        }).then(res => res.text()).then(msg => {
            alert(msg);
            if (msg.includes("成功")) {
                location.reload();
            }
        });
    }

    // 删除用户
    function deleteUser(id) {
        if (confirm("确定删除该用户吗？")) {
            fetch(`${pageContext.request.contextPath}/user/${id}`, {method: "DELETE"})
                .then(res => res.text()).then(msg => {
                alert(msg);
                if (msg.includes("成功")) {
                    location.reload();
                }
            });
        }
    }
</script>
</body>
</html>