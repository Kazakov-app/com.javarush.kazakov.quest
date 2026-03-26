package com.javarush.kazakov.quest.controller;

import com.javarush.kazakov.quest.model.Question;
import com.javarush.kazakov.quest.repository.GameRepository;
import com.javarush.kazakov.quest.service.GameService;
import com.javarush.kazakov.quest.service.GameStepResult;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet(urlPatterns = {"/", "/start", "/game", "/answer", "/result", "/restart"})
public class GameController extends HttpServlet {
    private static final String PLAYER_NAME = "playerName";
    private static final String GAMES_PLAYED = "gamesPlayed";
    private static final String CURRENT_QUESTION_ID = "currentQuestionId";
    private static final String WIN_RESULT = "winResult";

    private final GameService gameService = new GameService(new GameRepository());

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        setUtf8(response, request);

        String servletPath = request.getServletPath();
        switch (servletPath) {
            case "/" -> showWelcome(request, response);
            case "/game" -> showQuestion(request, response);
            case "/result" -> showResult(request, response);
            case "/restart" -> restartGame(request, response);
            default -> response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        setUtf8(response, request);

        String servletPath = request.getServletPath();
        switch (servletPath) {
            case "/start" -> startGame(request, response);
            case "/answer" -> handleAnswer(request, response);
            default -> response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    private void showWelcome(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/jsp/welcome.jsp").forward(request, response);
    }

    private void startGame(HttpServletRequest request, HttpServletResponse response) throws IOException {
        HttpSession session = request.getSession(true);
        String playerName = request.getParameter("playerName");
        if (playerName == null || playerName.trim().isEmpty()) {
            playerName = "Игрок";
        } else {
            playerName = playerName.trim();
        }

        session.setAttribute(PLAYER_NAME, playerName);
        session.setAttribute(GAMES_PLAYED, 1);
        session.setAttribute(CURRENT_QUESTION_ID, gameService.getFirstQuestionId());
        session.removeAttribute(WIN_RESULT);

        response.sendRedirect(request.getContextPath() + "/game");
    }

    private void showQuestion(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute(CURRENT_QUESTION_ID) == null) {
            response.sendRedirect(request.getContextPath() + "/");
            return;
        }

        Long questionId = asLong(session.getAttribute(CURRENT_QUESTION_ID));
        if (questionId == null) {
            response.sendRedirect(request.getContextPath() + "/");
            return;
        }

        Question question = gameService.getQuestion(questionId);
        if (question == null) {
            response.sendRedirect(request.getContextPath() + "/");
            return;
        }

        request.setAttribute("question", question);
        request.setAttribute("playerName", session.getAttribute(PLAYER_NAME));
        request.setAttribute("gamesPlayed", session.getAttribute(GAMES_PLAYED));
        request.getRequestDispatcher("/WEB-INF/jsp/question.jsp").forward(request, response);
    }

    private void handleAnswer(HttpServletRequest request, HttpServletResponse response) throws IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute(CURRENT_QUESTION_ID) == null) {
            response.sendRedirect(request.getContextPath() + "/");
            return;
        }

        Long currentQuestionId = asLong(session.getAttribute(CURRENT_QUESTION_ID));
        Long answerId = parseLong(request.getParameter("answerId"));
        if (currentQuestionId == null || answerId == null) {
            response.sendRedirect(request.getContextPath() + "/game");
            return;
        }

        GameStepResult stepResult = gameService.processAnswer(currentQuestionId, answerId);
        if (stepResult.getStatus() == GameStepResult.Status.NEXT) {
            session.setAttribute(CURRENT_QUESTION_ID, stepResult.getNextQuestionId());
            response.sendRedirect(request.getContextPath() + "/game");
            return;
        }

        if (stepResult.getStatus() == GameStepResult.Status.WIN) {
            session.setAttribute(WIN_RESULT, true);
            response.sendRedirect(request.getContextPath() + "/result");
            return;
        }

        if (stepResult.getStatus() == GameStepResult.Status.LOSE) {
            session.setAttribute(WIN_RESULT, false);
            response.sendRedirect(request.getContextPath() + "/result");
            return;
        }

        response.sendRedirect(request.getContextPath() + "/game");
    }

    private void showResult(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute(WIN_RESULT) == null) {
            response.sendRedirect(request.getContextPath() + "/");
            return;
        }

        request.setAttribute("win", session.getAttribute(WIN_RESULT));
        request.getRequestDispatcher("/WEB-INF/jsp/result.jsp").forward(request, response);
    }

    private void restartGame(HttpServletRequest request, HttpServletResponse response) throws IOException {
        HttpSession session = request.getSession(false);
        if (session == null) {
            response.sendRedirect(request.getContextPath() + "/");
            return;
        }

        Integer gamesPlayed = asInteger(session.getAttribute(GAMES_PLAYED));
        if (gamesPlayed == null) {
            gamesPlayed = 0;
        }

        session.setAttribute(GAMES_PLAYED, gamesPlayed + 1);
        session.setAttribute(CURRENT_QUESTION_ID, gameService.getFirstQuestionId());
        session.removeAttribute(WIN_RESULT);
        response.sendRedirect(request.getContextPath() + "/game");
    }

    private void setUtf8(HttpServletResponse response, HttpServletRequest request) throws IOException {
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
    }

    private Long parseLong(String value) {
        try {
            return Long.parseLong(value);
        } catch (Exception ignored) {
            return null;
        }
    }

    private Long asLong(Object value) {
        if (value instanceof Long longValue) {
            return longValue;
        }
        if (value instanceof Integer integerValue) {
            return integerValue.longValue();
        }
        return null;
    }

    private Integer asInteger(Object value) {
        if (value instanceof Integer integerValue) {
            return integerValue;
        }
        if (value instanceof Long longValue) {
            return longValue.intValue();
        }
        return null;
    }
}
