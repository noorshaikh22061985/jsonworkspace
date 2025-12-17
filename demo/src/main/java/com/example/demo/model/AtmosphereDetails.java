package com.example.demo.model;

public class AtmosphereDetails {
    private String condition;
    private int humidity;

    public AtmosphereDetails(String condition, int humidity) {
        this.condition = condition;
        this.humidity = humidity;
    }

    public String getCondition() { return condition; }
    public int getHumidity() { return humidity; }
}
