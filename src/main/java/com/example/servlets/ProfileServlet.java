package com.example.servlets;

import com.example.model.User;
import com.example.service.UserService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/profile")
public class ProfileServlet extends HttpServlet {

    private final UserService userService = new UserService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        Integer userId = (Integer) session.getAttribute("userId");
        
        if (userId == null) {
            // На всякий случай, если фильтр не сработал (хотя должен)
            resp.sendRedirect("/");
            return;
        }

        // Используем сервис для поиска по ID
        User user = userService.findById(userId);

        if (user != null) {
            req.setAttribute("user", user);
            req.getRequestDispatcher("/profile.jsp").forward(req, resp);
        } else {
            // Если пользователь с таким ID не найден (например, удален из "БД")
            session.invalidate();
            resp.sendRedirect("/");
        }
    }
}