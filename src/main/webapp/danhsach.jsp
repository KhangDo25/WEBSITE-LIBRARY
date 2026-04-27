<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="controller.BookItem" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Danh Sách Sách Mượn</title>
</head>
<body>
    
    <%
        // Kiểm tra Session: Nếu chưa đăng nhập thì chuyển hướng về login
        if (session.getAttribute("isLoggedIn") == null || !(Boolean)session.getAttribute("isLoggedIn")) {
            response.sendRedirect("login.jsp");
            return;
        }
        
        String username = (String) session.getAttribute("currentUser");
        
        // Lấy danh sách sách từ Session
        @SuppressWarnings("unchecked")
        List<BookItem> bookList = (List<BookItem>) session.getAttribute("bookList");
        
        // Hiển thị thông báo (nếu có, từ DeleteServlet)
        String msg = (String) session.getAttribute("msg");
        if (msg != null) {
            session.removeAttribute("msg"); // Xóa thông báo sau khi hiển thị
    %>
            <p style="color: blue; font-weight: bold;"><%= msg %></p>
    <%
        }
    %>
    
    <h1>Chào mừng, **<%= username %>**!</h1>
    <p><a href="logout">Đăng Xuất</a> | <a href="index.jsp">Trở về trang Đặt Mượn Sách</a></p>

    <hr>
    
    <h2>📚 Danh Sách Sách Đang Mượn (Demo Xóa)</h2>
    
    <% if (bookList != null && !bookList.isEmpty()) { %>
        <table border="1" cellpadding="10" cellspacing="0">
            <tr>
                <th>ID</th>
                <th>Tên Sách</th>
                <th>Số Lượng</th>
                <th>Hành động</th>
            </tr>
            <% 
                for (BookItem item : bookList) { 
            %>
                <tr>
                    <td><%= item.getId() %></td>
                    <td><%= item.getName() %></td>
                    <td><%= item.getQuantity() %></td>
                    <td>
                        <a href="deleteBook?id=<%= item.getId() %>" 
                           onclick="return confirm('Bạn có chắc chắn muốn xóa mục này?');"
                           style="color: red; font-weight: bold;">[Xóa Sách]</a>
                    </td>
                </tr>
            <% 
                } 
            %>
        </table>
    <% } else { %>
        <p>Danh sách sách mượn hiện đang trống.</p>
    <% } %>

</body>
</html>