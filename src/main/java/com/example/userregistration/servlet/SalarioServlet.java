package com.example.userregistration.servlet;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet(name = "salarioServlet", value = "/salario")
public class SalarioServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        try {
            double salarioBruto = Double.parseDouble(request.getParameter("salarioBruto"));
            double desconto;
            double salarioLiquido;

            if (salarioBruto <= 1320.00) {
                desconto = salarioBruto * 0.075;
            } else if (salarioBruto <= 2751.29) {
                desconto = salarioBruto * 0.09;
            } else if (salarioBruto <= 3856.94) {
                desconto = salarioBruto * 0.12;
            } else if (salarioBruto <= 7507.49) {
                desconto = salarioBruto * 0.14;
            } else {
                desconto = 825.82; // teto fixo
            }

            salarioLiquido = salarioBruto - desconto;

            // Envia dados para o JSP
            request.setAttribute("salarioBruto", salarioBruto);
            request.setAttribute("desconto", desconto);
            request.setAttribute("salarioLiquido", salarioLiquido);

            RequestDispatcher dispatcher = request.getRequestDispatcher("resultadoSalario.jsp");
            dispatcher.forward(request, response);

        } catch (NumberFormatException e) {
            // caso o usuário digite texto ou valor inválido
            response.sendRedirect("unexpectedError.jsp");
        }
    }
}

