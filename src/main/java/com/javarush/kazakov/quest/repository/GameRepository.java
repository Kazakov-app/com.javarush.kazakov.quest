package com.javarush.kazakov.quest.repository;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.javarush.kazakov.quest.model.GameData;
import com.javarush.kazakov.quest.model.Question;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GameRepository {
    private final Map<Long, Question> questionsById = new HashMap<>();
    private long firstQuestionId;

    public GameRepository() {
        loadFromJson("/GameRepository.json");
    }

    public Question findById(long id) {
        return questionsById.get(id);
    }

    public long getFirstQuestionId() {
        return firstQuestionId;
    }

    private void loadFromJson(String resourcePath) {
        ObjectMapper mapper = new ObjectMapper();
        try (InputStream inputStream = GameRepository.class.getResourceAsStream(resourcePath)) {
            if (inputStream == null) {
                throw new IllegalStateException("JSON file not found: " + resourcePath);
            }

            GameData gameData = mapper.readValue(inputStream, GameData.class);
            List<Question> questions = gameData.getQuestions();
            if (questions == null || questions.isEmpty()) {
                throw new IllegalStateException("Questions are empty in JSON");
            }

            firstQuestionId = questions.get(0).getId();
            for (Question question : questions) {
                questionsById.put(question.getId(), question);
            }
        } catch (IOException e) {
            throw new IllegalStateException("Cannot load JSON data", e);
        }
    }
}
