package com.khambenh.filters;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebFilter(filterName = "AuthFilter", urlPatterns = {"/*"})
public class AuthFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        // Ép kiểu ServletRequest thành HttpServletRequest để lấy được các thông tin của HTTP (như URL, Session)
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        // Lấy đường dẫn người dùng đang muốn truy cập (ví dụ: /KhamBenhMVC/doctors)
        String uri = req.getRequestURI();
        
        // Ngoại lệ: Cho phép truy cập thẳng mà KHÔNG CẦN ĐĂNG NHẬP đối với:
        // - Trang đăng nhập (/login)
        // - Trang đăng ký (/register)
        // - Các tệp tĩnh như CSS, JS, Hình ảnh (/assets/)
        // - Các trang JSP gốc (tránh lỗi vòng lặp chuyển hướng)
        if (uri.endsWith("login") || uri.endsWith("register") || uri.contains("/assets/") || uri.endsWith(".jsp") && !uri.contains("/views/")) {
            chain.doFilter(request, response); // Cho phép đi qua bộ lọc
            return;
        }

        // Kiểm tra xem người dùng đã đăng nhập chưa
        // Tham số false: Nghĩa là nếu chưa có Session thì đừng tự động tạo cái mới
        HttpSession session = req.getSession(false);
        boolean isLoggedIn = (session != null && session.getAttribute("LOGIN_USER") != null);

        if (isLoggedIn) {
            // Đã đăng nhập -> Cho phép đi tiếp vào các Controller (Servlet) bên trong
            chain.doFilter(request, response);
        } else {
            // Chưa đăng nhập -> Chặn lại và ép chuyển hướng về trang Đăng nhập
            res.sendRedirect(req.getContextPath() + "/login");
        }
    }

    @Override
    public void destroy() {
    }
}
