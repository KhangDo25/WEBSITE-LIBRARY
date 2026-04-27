package controller;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/deleteBook")
public class DeleteBookServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        
        // Kiểm tra xem đã đăng nhập chưa và có danh sách sách không
        if (session == null || session.getAttribute("isLoggedIn") == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        // Lấy ID sách cần xóa từ tham số URL
        String bookIdStr = request.getParameter("id");
        if (bookIdStr != null) {
            try {
                int bookId = Integer.parseInt(bookIdStr);
                
                @SuppressWarnings("unchecked")
                List<BookItem> bookList = (List<BookItem>) session.getAttribute("bookList");
                
                if (bookList != null) {
                    // Xóa sách khỏi danh sách dựa trên ID
                    bookList.removeIf(item -> item.getId() == bookId);
                    session.setAttribute("msg", "Đã xóa mục sách có ID: " + bookId);
                }
                
            } catch (NumberFormatException e) {
                session.setAttribute("msg", "Lỗi: ID sách không hợp lệ.");
            }
        }
        
        // Chuyển hướng về trang danh sách để cập nhật
        response.sendRedirect(request.getContextPath() + "/danhsach.jsp");
    }
}