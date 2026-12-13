package com.securecart;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        String validUser = System.getenv("APP_USERNAME");
        String validPassword = System.getenv("APP_PASSWORD");

        if (AuthValidator.isValid(username, password, validUser, validPassword)) {
            HttpSession session = request.getSession();
            session.setAttribute("user", username);
            response.sendRedirect("products");
        } else {
            response.sendRedirect("index.jsp?error=1");
        }
    }
}
