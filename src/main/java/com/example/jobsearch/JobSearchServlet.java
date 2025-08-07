package com.example.jobsearch;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.util.*;

public class JobSearchServlet extends HttpServlet {
    private static final List<String> jobs = Arrays.asList(
        "Desenvolvedor Java - São Paulo",
        "Analista de Sistemas - Remoto",
        "Dev Frontend - React - Rio de Janeiro",
        "Estágio em TI - Belo Horizonte",
        "Engenheiro de Software - Curitiba"
    );

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String keyword = request.getParameter("keyword").toLowerCase();
        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();
        out.println("<html><head><title>Resultados</title><link rel='stylesheet' href='styles.css'></head><body>");
        out.println("<h1>Resultados para: " + keyword + "</h1><ul>");

        for (String job : jobs) {
            if (job.toLowerCase().contains(keyword)) {
                out.println("<li>" + job + "</li>");
            }
        }

        out.println("</ul><a href='index.html'>Voltar</a></body></html>");
    }
}
