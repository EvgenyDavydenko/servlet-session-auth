package com.example.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/")
public class HomeServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        
        HttpSession session = req.getSession(false);
        
        // Проверяем, есть ли ошибка в сессии
        if (session != null && session.getAttribute("errorMessage") != null) {
            // Перекладываем ошибку из сессии в request
            String error = (String) session.getAttribute("errorMessage");
            req.setAttribute("err", error);
            
            // Удаляем ошибку из сессии, чтобы она не показывалась повторно
            session.removeAttribute("errorMessage");
        }
        
        // Передаем управление на JSP (View)
        // Forward сохраняет атрибуты request, в отличие от redirect
        req.getRequestDispatcher("/home.jsp").forward(req, res);
    }
}