package com.example.userregistration.servlet;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;

@WebServlet(name = "gradeServlet", value = "/grade")
public class GradeServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            // Obtém os parâmetros do formulário
            double nota1 = Double.parseDouble(request.getParameter("nota1"));
            double nota2 = Double.parseDouble(request.getParameter("nota2"));
            double nota3 = Double.parseDouble(request.getParameter("nota3"));

            // Calcula a média
            double media = (nota1 + nota2 * 2 + nota3 * 3) / 6;

            // Define o status
            String status = (media >= 7) ? "Aprovado ✅" : "Reprovado ❌";

            // Envia os dados para o JSP
            request.setAttribute("nota1", nota1);
            request.setAttribute("nota2", nota2);
            request.setAttribute("nota3", nota3);
            request.setAttribute("media", String.format("%.2f", media));
            request.setAttribute("status", status);

            request.getRequestDispatcher("/result.jsp").forward(request, response);
        } catch (NumberFormatException e) {
            request.setAttribute("erro", "Digite apenas números válidos para as notas!");
            request.getRequestDispatcher("erro.jsp").forward(request, response);
        }

    }
}

