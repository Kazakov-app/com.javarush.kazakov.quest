package com.javarush.kazakov.quest.service;

public class GameStepResult {
    public enum Status {
        NEXT,
        WIN,
        LOSE,
        INVALID
    }

    private final Status status;
    private final Long nextQuestionId;

    private GameStepResult(Status status, Long nextQuestionId) {
        this.status = status;
        this.nextQuestionId = nextQuestionId;
    }

    public static GameStepResult next(long nextQuestionId) {
        return new GameStepResult(Status.NEXT, nextQuestionId);
    }

    public static GameStepResult win() {
        return new GameStepResult(Status.WIN, null);
    }

    public static GameStepResult lose() {
        return new GameStepResult(Status.LOSE, null);
    }

    public static GameStepResult invalid() {
        return new GameStepResult(Status.INVALID, null);
    }

    public Status getStatus() {
        return status;
    }

    public Long getNextQuestionId() {
        return nextQuestionId;
    }
}
