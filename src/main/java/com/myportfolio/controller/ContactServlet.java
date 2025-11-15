package com.myportfolio.controller;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// Đường dẫn URL để gọi Servlet này
@WebServlet(name = "ContactServlet", urlPatterns = {"/ContactServlet"})
public class ContactServlet extends HttpServlet {

    // Xử lý request POST từ form HTML
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // 1. Cấu hình tiếng Việt
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        // 2. Lấy dữ liệu từ form
        String name = request.getParameter("name");
        String email = request.getParameter("email");

        // 3. Phản hồi lại cho người dùng
        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head><title>Kết quả</title>");
            out.println("<link rel='stylesheet' href='style.css'></head>"); // Tái sử dụng CSS
            out.println("<body>");
            out.println("<div class='container'>");
            out.println("<h2>Cảm ơn bạn, " + name + "!</h2>");
            out.println("<p>Chúng tôi đã nhận được email: " + email + "</p>");
            out.println("<a href='index.html' class='btn'>Quay lại trang chủ</a>");
            out.println("</div>");
            out.println("</body>");
            out.println("</html>");
        }
    }
}