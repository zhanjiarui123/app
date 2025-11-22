package com.example.myapplication;

public class DailyWeather {
    private String date;       // 日期
    private String condition;  // 天气状况
    private String highTemp;   // 最高温
    private String lowTemp;    // 最低温

    public DailyWeather(String date, String condition, String highTemp, String lowTemp) {
        this.date = date;
        this.condition = condition;
        this.highTemp = highTemp;
        this.lowTemp = lowTemp;
    }

    public String getDate() { return date; }
    public String getCondition() { return condition; }
    public String getHighTemp() { return highTemp; }
    public String getLowTemp() { return lowTemp; }
}