package com.example.myapplication;

import java.util.List;

public class Weather {
    private String location;        // 城市/地区
    private String currentTemp;     // 当前温度
    private String condition;       // 当前天气状况
    private String highTemp;        // 今日最高温
    private String lowTemp;         // 今日最低温
    private String updateTime;      // 更新时间
    private List<DailyWeather> dailyWeathers; // 15天预报列表
    private List<LifeIndex> lifeIndexes;       // 生活指数列表

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public String getCurrentTemp() { return currentTemp; }
    public void setCurrentTemp(String currentTemp) { this.currentTemp = currentTemp; }
    public String getCondition() { return condition; }
    public void setCondition(String condition) { this.condition = condition; }
    public String getHighTemp() { return highTemp; }
    public void setHighTemp(String highTemp) { this.highTemp = highTemp; }
    public String getLowTemp() { return lowTemp; }
    public void setLowTemp(String lowTemp) { this.lowTemp = lowTemp; }
    public String getUpdateTime() { return updateTime; }
    public void setUpdateTime(String updateTime) { this.updateTime = updateTime; }
    public List<DailyWeather> getDailyWeathers() { return dailyWeathers; }
    public void setDailyWeathers(List<DailyWeather> dailyWeathers) { this.dailyWeathers = dailyWeathers; }
    public List<LifeIndex> getLifeIndexes() { return lifeIndexes; }
    public void setLifeIndexes(List<LifeIndex> lifeIndexes) { this.lifeIndexes = lifeIndexes; }
}