package com.javarush.kazakov.quest.service;

import com.javarush.kazakov.quest.model.Answer;
import com.javarush.kazakov.quest.model.Question;
import com.javarush.kazakov.quest.repository.GameRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GameServiceTest {
    @Mock
    private GameRepository gameRepository;

    @InjectMocks
    private GameService gameService;

    @Test
    void shouldMoveToNextQuestion() {
        Question q1 = question(1L, answerWithNext(11L, 2L), loseAnswer(12L));
        when(gameRepository.findById(1L)).thenReturn(q1);

        GameStepResult result = gameService.processAnswer(1L, 11L);

        assertEquals(GameStepResult.Status.NEXT, result.getStatus());
        assertEquals(2L, result.getNextQuestionId());
    }

    @Test
    void shouldReturnWinWhenGoodFinish() {
        Question q4 = question(4L, winAnswer(41L), loseAnswer(42L));
        when(gameRepository.findById(4L)).thenReturn(q4);

        GameStepResult result = gameService.processAnswer(4L, 41L);

        assertEquals(GameStepResult.Status.WIN, result.getStatus());
    }

    @Test
    void shouldReturnLoseWhenBadFinish() {
        Question q2 = question(2L, loseAnswer(22L));
        when(gameRepository.findById(2L)).thenReturn(q2);

        GameStepResult result = gameService.processAnswer(2L, 22L);

        assertEquals(GameStepResult.Status.LOSE, result.getStatus());
    }

    private Question question(long id, Answer... answers) {
        Question question = new Question();
        question.setId(id);
        question.setText("Q" + id);
        question.setAnswers(List.of(answers));
        return question;
    }

    private Answer answerWithNext(long id, long nextQuestionId) {
        Answer answer = new Answer();
        answer.setId(id);
        answer.setText("next");
        answer.setNextQuestionId(nextQuestionId);
        return answer;
    }

    private Answer winAnswer(long id) {
        Answer answer = new Answer();
        answer.setId(id);
        answer.setText("win");
        answer.setGoodFinish(true);
        return answer;
    }

    private Answer loseAnswer(long id) {
        Answer answer = new Answer();
        answer.setId(id);
        answer.setText("lose");
        answer.setGoodFinish(false);
        return answer;
    }
}
