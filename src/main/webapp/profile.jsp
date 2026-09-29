<%@page language="java" contentType="text/html; charset=UTF-8"%>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>Профиль пользователя</title>
</head>
<body>
    <h1>Профиль пользователя</h1>

    <% if (request.getAttribute("user") != null) { %>
        <ul>
            <li><strong>ID:</strong> ${user.id}</li>
            <li><strong>Имя:</strong> ${user.username}</li>
            <li><strong>Email:</strong> ${user.email}</li>
        </ul>
    <% } else { %>
        <p>Ошибка загрузки данных пользователя.</p>
    <% } %>
    
    <br>
    <form action="/logout" method="post">
        <button type="submit">Выйти</button>
    </form>
    
    <br>
    <a href="/">На главную</a>
</body>
</html>