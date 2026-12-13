package com.securecart;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/products")
public class ProductServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("index.jsp");
            return;
        }

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<html><head><title>SecureCart Products</title></head><body>");
        out.println("<h1>Welcome to SecureCart</h1>");
        out.println("<h2>Available Products</h2>");
        out.println("<ul>");
        out.println("<li>Laptop - Rs. 55000</li>");
        out.println("<li>Smartphone - Rs. 25000</li>");
        out.println("<li>Headphones - Rs. 2000</li>");
        out.println("</ul>");
        out.println("<a href='logout'>Logout</a>");
        out.println("</body></html>");
    }
}
