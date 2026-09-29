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

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private final UserService userService = new UserService();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        // Используем сервис для поиска
        User user = userService.findByUsername(username);

        if (user != null && user.getPassword().equals(password)) {
            HttpSession session = req.getSession(true);
            // Очищаем старые ошибки из сессии
            session.removeAttribute("errorMessage");
            // Сохраняем ТОЛЬКО ID
            session.setAttribute("userId", user.getId());
            resp.sendRedirect("/profile");
        } else {
            HttpSession session = req.getSession(true);
            session.setAttribute("errorMessage", "Неверное имя пользователя или пароль");
            resp.sendRedirect("/");
        }
    }
}