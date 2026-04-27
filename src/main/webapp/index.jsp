<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Phiếu Đăng Ký Đọc Sách</title>
</head>
<body>
    <% 
        boolean loggedIn = (session.getAttribute("isLoggedIn") != null && (Boolean)session.getAttribute("isLoggedIn"));
        if (!loggedIn) {
            response.sendRedirect("login.jsp");
            return; 
        }

        String currentUserName = (String) session.getAttribute("currentUser");
    %>
    
    <div style="border-bottom: 2px solid #CCC; padding-bottom: 10px; margin-bottom: 20px;">
        <span style="font-weight: bold; color: green;">Xin chào, <%= currentUserName %>!</span> 
        | <a href="danhsach.jsp">Quản lý Sách Mượn</a>
        | <a href="logout">Đăng Xuất</a>
    </div>
    
    <h1>Phiếu Đăng Ký Mượn Sách</h1>
    <form action="validationServlet" method="post">
        
        <label for="username">Tên người dùng:</label>
        <input type="text" id="username" name="username" placeholder="Ví dụ: Nguyen Van A"
               value="<%= request.getAttribute("username") != null ? request.getAttribute("username") : "" %>" required><br><br>

        <label for="the_loai">Thể loại yêu thích:</label>
        <select id="the_loai" name="the_loai">
            <option value="Khoa học">Khoa học</option>
            <option value="Lịch sử">Lịch sử</option>
            <option value="Thiên văn học">Thiên văn học</option>
        </select><br><br>

        <label for="sl_sach">Số lượng sách (sl sách):</label>
        <input type="number" id="sl_sach" name="sl_sach" min="1" placeholder="Nhập số lượng > 0"
               value="<%= request.getAttribute("sl_sach") != null ? request.getAttribute("sl_sach") : "" %>" required><br><br>

        <label>Loại Đăng Ký (typeSub):</label><br>
        <input type="radio" id="sub_nam" name="typeSub" value="nam" checked>
        <label for="sub_nam">Đăng Ký Theo Năm</label><br>
        <input type="radio" id="sub_thang" name="typeSub" value="thang">
        <label for="sub_thang">Đăng Ký Theo Tháng</label><br><br>
        
        <label for="ngay_muon">Ngày mượn:</label>
        <input type="date" id="ngay_muon" name="ngay_muon" 
               value="<%= request.getAttribute("ngay_muon") != null ? request.getAttribute("ngay_muon") : "" %>" required><br><br>

        <% if (request.getAttribute("error") != null) { %>
            <p style="color: red; border: 1px solid red; padding: 10px;">
                <strong>Lỗi:</strong> <%= request.getAttribute("error") %>
            </p>
        <% } %>

        <input type="submit" value="Xác nhận Đơn Hàng">
    </form>
    
    <hr>
    <p>Demo chuyển hướng (Bài 3): <a href="redirect">Chuyển đến trang Hello World</a></p>
</body>
</html>