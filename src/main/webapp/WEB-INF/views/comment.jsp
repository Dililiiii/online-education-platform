<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>用户评论 - 在线教育平台</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/css/common.css">
</head>
<body>
<!-- 顶部导航 -->
<div class="header">
    <div class="container">
        <div class="header-title">在线教育平台</div>
        <div class="header-nav">
            <a href="${pageContext.request.contextPath}/user/index">首页</a>
            <a href="${pageContext.request.contextPath}/comment/page">我的评论</a>
            <c:if test="${user.role == 'admin' || user.role == 'teacher'}">
                <a href="${pageContext.request.contextPath}/comment/all">所有评论</a>
            </c:if>
            <a href="${pageContext.request.contextPath}/user/logout">退出登录</a>
        </div>
    </div>
</div>

<!-- 评论主体 -->
<div class="container">
    <!-- 发布评论表单 -->
    <div class="card" style="max-width: 800px;">
        <div class="form-title">发布评论</div>
        <form action="${pageContext.request.contextPath}/comment/add" method="post">
            <div class="form-group">
                <label>评论内容</label>
                <textarea name="content" rows="4" placeholder="请输入评论内容..." required
                          style="width:100%; padding:10px; border:1px solid #E5E6EB; border-radius:4px;"></textarea>
            </div>
            <button type="submit" class="btn btn-primary">发布</button>
            <div class="error-text">${msg}</div>
        </form>
    </div>

    <!-- 我的评论列表 -->
    <div class="card" style="max-width: 800px; margin-top: 20px;">
        <div class="form-title">我的评论</div>
        <c:if test="${empty commentList}">
            <div style="text-align: center; padding: 20px; color: #999;">暂无评论</div>
        </c:if>
        <c:if test="${not empty commentList}">
            <div class="table-container">
                <table class="data-table">
                    <thead>
                    <tr>
                        <th>评论内容</th>
                        <th>发布时间</th>
                    </tr>
                    </thead>
                    <tbody>
                    <c:forEach items="${commentList}" var="c">
                        <tr>
                            <td>${c.content}</td>
                            <td>${c.createTime}</td>
                        </tr>
                    </c:forEach>
                    </tbody>
                </table>
            </div>
        </c:if>
    </div>

    <!-- 所有评论（仅管理员/教师可见） -->
    <c:if test="${not empty allComments}">
        <div class="card" style="max-width: 800px; margin-top: 20px;">
            <div class="form-title">所有用户评论</div>
            <div class="table-container">
                <table class="data-table">
                    <thead>
                    <tr>
                        <th>评论人</th>
                        <th>评论内容</th>
                        <th>发布时间</th>
                    </tr>
                    </thead>
                    <tbody>
                    <c:forEach items="${allComments}" var="c">
                        <tr>
                            <td>${c.username}</td>
                            <td>${c.content}</td>
                            <td>${c.createTime}</td>
                        </tr>
                    </c:forEach>
                    </tbody>
                </table>
            </div>
        </div>
    </c:if>
</div>

<!-- 底部版权 -->
<div class="footer">
    © 2025 在线教育平台 版权所有
</div>
</body>
</html>