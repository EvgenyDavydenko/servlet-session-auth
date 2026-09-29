<%@page language="java" contentType="text/html; charset=UTF-8"%>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>Вход в систему</title>
</head>
<body>
    <h1>Авторизация</h1>

    <% if (request.getAttribute("err") != null) { %>
        <p style="color: red;">${err}</p>
    <% } %>

    <form action="/login" method="post">
        <label>Имя пользователя:</label><br>
        <input type="text" name="username" required><br><br>
        
        <label>Пароль:</label><br>
        <input type="password" name="password" required><br><br>
        
        <button type="submit">Войти</button>
    </form>

    <br>
    <!-- Ссылка на профиль -->
    <a href="/profile">Перейти в профиль</a>
</body>
</html>