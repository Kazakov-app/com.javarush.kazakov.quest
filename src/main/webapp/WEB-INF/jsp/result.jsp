<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>Результат</title>
</head>
<body>
<c:choose>
    <c:when test="${win}">
        <h2>Ееее, Победа! Ты стал Java разработчиком.</h2>
    </c:when>
    <c:otherwise>
        <h2>Эх, так тебе разработчиком не стать. Попробуй еще раз.</h2>
    </c:otherwise>
</c:choose>

<form method="get" action="${pageContext.request.contextPath}/restart">
    <button type="submit">Рестарт</button>
</form>
</body>
</html>
