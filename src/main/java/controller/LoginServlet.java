package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    // Giả lập tài khoản
    private static final String VALID_USER = "admin";
    private static final String VALID_PASS = "123";

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        request.setCharacterEncoding("UTF-8");
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        
        // Kiểm tra thông tin đăng nhập
        if (VALID_USER.equals(username) && VALID_PASS.equals(password)) {
            // Đăng nhập thành công:
            HttpSession session = request.getSession();
            session.setAttribute("isLoggedIn", true);
            session.setAttribute("currentUser", username);
            
            // Khởi tạo danh sách sách mượn giả lập (dùng session để lưu trữ)
            if (session.getAttribute("bookList") == null) {
                // Tạo một danh sách giả lập ban đầu
                java.util.List<BookItem> initialList = new java.util.ArrayList<>();
                initialList.add(new BookItem(101, "Sử Việt", 1));
                initialList.add(new BookItem(102, "Lập trình Java", 3));
                initialList.add(new BookItem(103, "Vật lý Thiên văn", 2));
                session.setAttribute("bookList", initialList);
            }

            // Chuyển hướng về trang danh sách (hoặc trang index chính)
            response.sendRedirect(request.getContextPath() + "/danhsach.jsp");
            
        } else {
            // Đăng nhập thất bại:
            request.setAttribute("error", "Tên đăng nhập hoặc mật khẩu không đúng.");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
        }
    }
}