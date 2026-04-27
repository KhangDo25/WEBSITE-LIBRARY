package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false); // Không tạo session mới nếu chưa có
        if (session != null) {
            session.invalidate(); // Hủy toàn bộ session
        }
        
        // Chuyển hướng về trang đăng nhập
        response.sendRedirect(request.getContextPath() + "/login.jsp?msg=logout");
    }
}