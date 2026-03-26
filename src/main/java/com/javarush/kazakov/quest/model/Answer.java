package com.javarush.kazakov.quest.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Answer {
    private long id;
    private String text;
    private Long nextQuestionId;

    @JsonProperty("isGoodFinish")
    private Boolean goodFinish;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getText() { return text; }

    public void setText(String text) {
        this.text = text;
    }

    public Long getNextQuestionId() {
        return nextQuestionId;
    }

    public void setNextQuestionId(Long nextQuestionId) {
        this.nextQuestionId = nextQuestionId;
    }

    public Boolean getGoodFinish() {
        return goodFinish;
    }

    public void setGoodFinish(Boolean goodFinish) {
        this.goodFinish = goodFinish;
    }
}
