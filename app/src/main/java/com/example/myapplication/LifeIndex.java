package com.example.myapplication;

public class LifeIndex {
    private String name;    // 指数名称
    private String value;   // 指数建议

    public LifeIndex(String name, String value) {
        this.name = name;
        this.value = value;
    }

    public String getName() { return name; }
    public String getValue() { return value; }
}