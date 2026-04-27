<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Xác Nhận Đơn Hàng</title>
</head>
<body>
    <h1>Thông Tin Đặt Mượn Sách Đã Được Xác Nhận</h1>

    <%
        // Lấy các thuộc tính (đã kiểm tra null, tính toán) từ Servlet
        String username = (String) request.getAttribute("username");
        boolean isSubNam = (Boolean) request.getAttribute("isSubNam"); // Bài 1.2
        int sl_sach = (Integer) request.getAttribute("sl_sach");
        int so_ngay_doc_base = (Integer) request.getAttribute("so_ngay_doc_base");
        int ngay_lua_chon = (Integer) request.getAttribute("ngay_lua_chon");
        int so_ngay_muon_them = (Integer) request.getAttribute("so_ngay_muon_them");
        int so_ngay_muon_tong = (Integer) request.getAttribute("so_ngay_muon_tong");
        String ngay_tra_sach_format = (String) request.getAttribute("ngay_tra_sach_format"); // Bài 2
        String emails_list = (String) request.getAttribute("emails_list"); // Bài 3
    %>
    
    <table border="1" cellpadding="10" cellspacing="0">
        <tr>
            <td style="font-weight: bold;">Tên người dùng:</td>
            <td style="<%= isSubNam ? "background-color: #FFFFAA; font-weight: bold;" : "" %>">
                <%= username %> 
                <% if (isSubNam) { %>
                    (Đăng ký theo năm)
                <% } %>
            </td>
        </tr>
        <tr>
            <td style="font-weight: bold;">Thể loại yêu thích:</td>
            <td><%= request.getParameter("the_loai") %></td>
        </tr>
        <tr>
            <td style="font-weight: bold;">Số lượng sách:</td>
            <td><%= sl_sach %> quyển</td>
        </tr>
        <tr>
            <td style="font-weight: bold;">Ngày mượn:</td>
            <td><%= request.getAttribute("ngay_muon_str") %> (Ngày mượn trong tháng: **<%= ngay_lua_chon %>**)</td>
        </tr>
        <tr>
            <td colspan="2" style="background-color: #EEE; font-style: italic;">
                **Chi tiết tính toán Ngày trả sách:**
            </td>
        </tr>
        <tr>
            <td>Số ngày đọc cơ bản:</td>
            <td><%= so_ngay_doc_base %> ngày (Do SL sách <%= sl_sach > 10 ? "> 10" : "<= 10" %>)</td>
        </tr>
        <tr>
            <td>Số ngày mượn cộng thêm:</td>
            <td>+ <%= so_ngay_muon_them %> ngày (Do ngày mượn là ngày **<%= ngay_lua_chon % 2 != 0 ? "lẻ" : "chẵn" %>**)</td>
        </tr>
        <tr>
            <td>Tổng số ngày mượn:</td>
            <td><%= so_ngay_muon_tong %> ngày</td>
        </tr>
        <tr>
            <td style="font-weight: bold;">Ngày trả sách cần trả:</td>
            <td style="font-weight: bold; color: red; font-size: 1.2em;">
                <%= ngay_tra_sach_format %>
            </td>
        </tr>
    </table>
    
    <hr>
    
    <h2>Danh sách Email đọc từ `WEB-INF/Emails.txt`:</h2>
    <div style="border: 1px dashed #CCC; padding: 15px; background-color: #F8F8F8;">
        <%= emails_list %>
    </div>

</body>
</html>