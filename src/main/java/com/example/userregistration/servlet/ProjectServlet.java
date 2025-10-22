package com.example.userregistration.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "projectServlet", value = "/project")
public class ProjectServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            // Obtém os dados do formulário
            double horas = Double.parseDouble(request.getParameter("horas"));
            double valorHora = Double.parseDouble(request.getParameter("valorHora"));
            String linguagem = request.getParameter("linguagem");

            // Calcula o valor base
            double valorBase = horas * valorHora;

            // Custos adicionais
            double custoEnergia = valorBase * 0.02;
            double custoAluguel = valorBase * 0.10;
            double custoInss = valorBase * 0.08;

            // Valor total com custos
            double valorTotal = valorBase + custoEnergia + custoAluguel + custoInss;

            // Define atributos para o JSP
            request.setAttribute("linguagem", linguagem);
            request.setAttribute("valorBase", String.format("%.2f", valorBase));
            request.setAttribute("custoEnergia", String.format("%.2f", custoEnergia));
            request.setAttribute("custoAluguel", String.format("%.2f", custoAluguel));
            request.setAttribute("custoInss", String.format("%.2f", custoInss));
            request.setAttribute("valorTotal", String.format("%.2f", valorTotal));

            // Encaminha para o resultado
            request.getRequestDispatcher("projectResult.jsp").forward(request, response);

        } catch (Exception e) {
            request.setAttribute("erro", "Erro ao processar o cálculo. Verifique os valores informados.");
            request.getRequestDispatcher("erro.jsp").forward(request, response);
        }
    }
}

