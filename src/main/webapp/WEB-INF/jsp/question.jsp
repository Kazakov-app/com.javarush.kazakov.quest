<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>Вопрос</title>
</head>
<body>
<h2>${question.text}</h2>

<form method="post" action="${pageContext.request.contextPath}/answer">
    <c:forEach items="${question.answers}" var="answer">
        <div>
            <label>
                <input type="radio" name="answerId" value="${answer.id}" required>
                    ${answer.text}
            </label>
        </div>
    </c:forEach>
    <button type="submit">Ответить</button>
</form>

<hr>
<p>Статистика: </p>
<p>Игрок: ${playerName}</p>
<p>Количество игр: ${gamesPlayed}</p>
</body>
</html>
