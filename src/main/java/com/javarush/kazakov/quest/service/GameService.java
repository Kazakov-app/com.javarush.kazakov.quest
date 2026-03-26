package com.javarush.kazakov.quest.service;

import com.javarush.kazakov.quest.model.Answer;
import com.javarush.kazakov.quest.model.Question;
import com.javarush.kazakov.quest.repository.GameRepository;

public class GameService {
    private final GameRepository gameRepository;

    public GameService(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    public Question getQuestion(long questionId) {
        return gameRepository.findById(questionId);
    }

    public long getFirstQuestionId() {
        return gameRepository.getFirstQuestionId();
    }

    public GameStepResult processAnswer(long currentQuestionId, long answerId) {
        Question question = gameRepository.findById(currentQuestionId);
        if (question == null || question.getAnswers() == null) {
            return GameStepResult.invalid();
        }

        for (Answer answer : question.getAnswers()) {
            if (answer.getId() != answerId) {
                continue;
            }

            if (answer.getNextQuestionId() != null) {
                return GameStepResult.next(answer.getNextQuestionId());
            }

            if (Boolean.TRUE.equals(answer.getGoodFinish())) {
                return GameStepResult.win();
            }

            return GameStepResult.lose();
        }

        return GameStepResult.invalid();
    }
}
