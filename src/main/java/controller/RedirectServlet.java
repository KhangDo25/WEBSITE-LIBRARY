package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

// Mapping servlet: Khi truy cập /redirect sẽ chạy code này
@WebServlet("/redirect")
public class RedirectServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // Yêu cầu sử dụng doGet để sendDirect trang
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // --- Bài 3: Tạo 1 trang jsp khác (hello world) => sử dụng doGet => sendDirect trang ---
        
        // response.sendRedirect() sẽ gửi mã trạng thái 302 (Found) về client (trình duyệt), 
        // sau đó client sẽ tự động gửi yêu cầu GET mới đến URL đích.
        
        // request.getContextPath() trả về tên context root của ứng dụng (ví dụ: /WebsiteMuonSach)
        response.sendRedirect(request.getContextPath() + "/hello.jsp"); 
    }
}