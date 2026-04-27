package controller;

import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.stream.Collectors;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

// Mapping servlet: Khi truy cập /validationServlet sẽ chạy code này
@WebServlet("/validationServlet")
public class ValidationServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        doPost(request, response);
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Cài đặt UTF-8 cho request/response để xử lý tiếng Việt
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        
        // --- BẢO MẬT: Phải đăng nhập mới được gửi đơn hàng ---
        // Lấy session hiện tại, không tạo session mới nếu chưa có
        HttpSession session = request.getSession(false); 
        
        if (session == null || session.getAttribute("isLoggedIn") == null || 
            !(Boolean)session.getAttribute("isLoggedIn")) {
            
            // Nếu chưa đăng nhập hoặc session đã hết hạn, chuyển hướng về login
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return; // Dừng xử lý Servlet
        }
        // --- KẾT THÚC KIỂM TRA BẢO MẬT ---
        
        // 1. Lấy hết các giá trị của form login (Bài 3)
        String username = request.getParameter("username");
        String sl_sach_str = request.getParameter("sl_sach");
        String typeSub = request.getParameter("typeSub");
        String ngay_muon_str = request.getParameter("ngay_muon");
        String the_loai = request.getParameter("the_loai"); // Bài 1.3
        
        // Lưu lại các giá trị để hiển thị lại trên form nếu có lỗi
        request.setAttribute("username", username);
        request.setAttribute("sl_sach", sl_sach_str);
        request.setAttribute("ngay_muon", ngay_muon_str);
        
        // --- Bài 3: Kiểm tra null cho tất cả các phần (Client-side validation không đảm bảo) ---
        if (username == null || username.trim().isEmpty() || 
            sl_sach_str == null || sl_sach_str.trim().isEmpty() || 
            ngay_muon_str == null || ngay_muon_str.trim().isEmpty()) {
            
            request.setAttribute("error", "Vui lòng nhập đầy đủ Tên người dùng, Số lượng sách và Ngày mượn.");
            // Chuyển hướng về index.jsp để hiển thị lỗi (dùng forward)
            request.getRequestDispatcher("/index.jsp").forward(request, response);
            return;
        }

        int sl_sach;
        try {
            // --- Bài 3: Kiểm tra loại dữ liệu số (instance of Number) cho Số lượng sách ---
            sl_sach = Integer.parseInt(sl_sach_str);
            if (sl_sach <= 0) {
                // ném ngoại lệ nếu là số âm/0
                throw new NumberFormatException(); 
            }
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Số lượng sách phải là một số nguyên dương hợp lệ.");
            request.getRequestDispatcher("/index.jsp").forward(request, response);
            return;
        }
        
        // 2. --- Bài 1.1: Tính số ngày đọc (Base Reading Days) ---
        int so_ngay_doc_base;
        if (sl_sach > 10) {
            so_ngay_doc_base = 5; // nếu number (sl sách) > 10 thì tính số ngày đọc là 5
        } else {
            so_ngay_doc_base = 4; // còn bt là 4
        }
        
        // 3. --- Bài 2: Tính toán Ngày mượn/Ngày trả sách ---
        LocalDate ngay_muon;
        try {
            // Chuyển chuỗi ngày mượn sang đối tượng LocalDate để tính toán
            ngay_muon = LocalDate.parse(ngay_muon_str, DateTimeFormatter.ISO_DATE);
        } catch (DateTimeParseException e) {
            request.setAttribute("error", "Định dạng Ngày mượn không hợp lệ.");
            request.getRequestDispatcher("/index.jsp").forward(request, response);
            return;
        }

        // Lấy ngày trong tháng (1-31) của ngày mượn
        int ngay_lua_chon = ngay_muon.getDayOfMonth();
        
        // Tính số ngày mượn tổng được + thêm
        int so_ngay_muon_them;
        if (ngay_lua_chon % 2 != 0) {
            so_ngay_muon_them = 2; // Ngày lẻ (1, 3, 5, ...) => số ngày mượn tổng được + 2 ngày
        } else {
            so_ngay_muon_them = 5; // Ngày chẵn (2, 4, 6, ...) => số ngày mượn tổng + 5
        }
        
        // Tổng số ngày mượn = Ngày đọc cơ bản + Ngày thêm
        int so_ngay_muon_tong = so_ngay_doc_base + so_ngay_muon_them;
        
        // Tính ngày trả sách: Ngày mượn + Tổng số ngày mượn
        LocalDate ngay_tra_sach = ngay_muon.plusDays(so_ngay_muon_tong);
        
        // Định dạng ngày trả sách cho hiển thị (dd/MM/yyyy)
        String ngay_tra_sach_format = ngay_tra_sach.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        
        // 4. --- Bài 1.2: Xử lý highlight user name ---
        boolean isSubNam = "nam".equals(typeSub); // radio button typeSub => nếu họ đăng ký theo năm
        
        // 5. --- Bài 3: Đọc file Emails.txt trong WEB-INF ---
        // Sử dụng getRealPath() để lấy đường dẫn vật lý của file
        String emails_path = getServletContext().getRealPath("/WEB-INF/Emails.txt"); 
        String emails_content = "";
        
        if (emails_path != null) {
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(
                    new FileInputStream(emails_path), "UTF-8"))) {
                
                // Đọc từng dòng và nối lại, thêm tag <br> để xuống dòng trên HTML
                emails_content = reader.lines().collect(Collectors.joining("<br>"));
                
            } catch (FileNotFoundException e) {
                emails_content = "Lỗi: Không tìm thấy file Emails.txt tại: " + emails_path;
                e.printStackTrace();
            }
        } else {
            emails_content = "Lỗi: Không lấy được đường dẫn vật lý của file Emails.txt.";
        }
        
        // 6. Đặt thuộc tính để chuyển sang trang xác nhận (xacnhan.jsp)
        request.setAttribute("username", username);
        request.setAttribute("isSubNam", isSubNam); // Bài 1.2
        request.setAttribute("sl_sach", sl_sach);
        request.setAttribute("so_ngay_doc_base", so_ngay_doc_base);
        request.setAttribute("ngay_muon_str", ngay_muon_str);
        request.setAttribute("ngay_lua_chon", ngay_lua_chon); // Ngày trong tháng (lẻ/chẵn)
        request.setAttribute("so_ngay_muon_them", so_ngay_muon_them);
        request.setAttribute("so_ngay_muon_tong", so_ngay_muon_tong);
        request.setAttribute("ngay_tra_sach_format", ngay_tra_sach_format); // Ngày trả cuối cùng
        request.setAttribute("emails_list", emails_content); // Danh sách email (Bài 3)
        
        // Chuyển hướng đến xacnhan.jsp (sử dụng RequestDispatcher.forward)
        request.getRequestDispatcher("/xacnhan.jsp").forward(request, response);
    }
}