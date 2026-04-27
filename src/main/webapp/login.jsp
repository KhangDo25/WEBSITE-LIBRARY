<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Đăng Nhập Hệ Thống</title>
</head>
<body>
    <h1>Đăng Nhập 🔑</h1>
    
    <% 
        // Kiểm tra thông báo lỗi/thành công từ Servlet hoặc Logout
        String error = (String) request.getAttribute("error");
        if (error != null) { 
    %>
            <p style="color: red;">**<%= error %>**</p>
    <% 
        } else if (request.getParameter("msg") != null && request.getParameter("msg").equals("logout")) {
    %>
            <p style="color: green;">Bạn đã đăng xuất thành công.</p>
    <%
        }
    %>
    
    <p>Sử dụng tài khoản demo: **admin / 123**</p>
    <form action="login" method="post">
        <label for="username">Tên đăng nhập:</label>
        <input type="text" id="username" name="username" required><br><br>
        
        <label for="password">Mật khẩu:</label>
        <input type="password" id="password" name="password" required><br><br>
        
        <input type="submit" value="Đăng Nhập">
    </form>
</body>
</html>