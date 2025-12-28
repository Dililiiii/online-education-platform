<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>用户登录 - 在线教育平台</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/css/common.css">
</head>
<body>
<!-- 登录表单 - 全屏居中布局 -->
<div class="auth-container">
    <!-- 品牌标题 -->
    <div class="auth-brand">
        <h1>在线教育平台</h1>
    </div>

    <!-- 登录卡片 -->
    <div class="card auth-card">
        <div class="form-title">用户登录</div>
        <form action="${pageContext.request.contextPath}/user/login" method="post">
            <div class="form-group">
                <label for="username">用户名</label>
                <input type="text" id="username" name="username" required placeholder="请输入用户名">
            </div>
            <div class="form-group">
                <label for="password">密码</label>
                <input type="password" id="password" name="password" required placeholder="请输入密码">
            </div>
            <div class="error-text">${error}</div>
            <button type="submit" class="btn btn-primary">登录</button>
            <div class="link-text">
                还没有账号？<a href="${pageContext.request.contextPath}/user/register">立即注册</a>
            </div>
        </form>
    </div>
</div>


</body>
</html>