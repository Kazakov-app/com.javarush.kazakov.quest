# Текстовый квест (JavaRush)

Учебный проект на Java с использованием Servlets, JSP/JSTL, Maven и Tomcat 10.

## Технологии

- Java 17
- Jakarta Servlet API 6.0
- JSP + JSTL
- Maven
- Tomcat 10
- JUnit 5 + Mockito

## Запуск

1. Собрать проект:

   ```bash
   mvn clean package
   ```

2. Задеплоить файл `target/quest-1.0-SNAPSHOT.war` в Tomcat 10.
3. Открыть в браузере:

   ```text
   http://localhost:8080/quest-1.0-SNAPSHOT/
   ```

## URL

- `GET /` - стартовая страница
- `POST /start` - начать игру
- `GET /game` - показать вопрос
- `POST /answer` - обработать ответ
- `GET /result` - показать результат
- `GET /restart` - рестарт игры
