package com.example.userregistration.servlet;

import com.example.userregistration.model.User;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;

@WebServlet("/register")
public class UserServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");

        User user = new User(name, email);

        // Envia o objeto User para a próxima página JSP
        request.setAttribute("user", user);

        RequestDispatcher dispatcher = request.getRequestDispatcher("success.jsp");
        dispatcher.forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Simula dados de usuário
        request.setAttribute("username", "João Vicente");
        request.setAttribute("email", "joao@example.com");

        // Envia para a JSP
        request.getRequestDispatcher("/user.jsp").forward(request, response);
    }
}

