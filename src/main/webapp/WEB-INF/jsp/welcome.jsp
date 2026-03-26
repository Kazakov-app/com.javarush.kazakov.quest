<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>Текстовый квест</title>
</head>
<body>
<h1>Текстовый квест: путь Java разработчика</h1>
<form method="post" action="${pageContext.request.contextPath}/start">
    <label for="playerName">Введите имя:</label>
    <input type="text" id="playerName" name="playerName" required>
    <button type="submit">Начать</button>
</form>
</body>
</html>
