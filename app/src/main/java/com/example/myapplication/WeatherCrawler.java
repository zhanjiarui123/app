package com.example.myapplication;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class WeatherCrawler {
    // 墨迹天气光明区15天预报URL
    private static final String MOJI_WEATHER_URL = "https://tianqi.moji.com/forecast15/china/guangdong/guangming-district";

    // 爬取墨迹天气数据的方法
    public static Weather crawlMojiWeather() throws IOException {
        Weather weather = new Weather();
        // 连接网站（添加User-Agent模拟浏览器，避免被拦截）
        Document doc = Jsoup.connect(MOJI_WEATHER_URL)
                .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36")
                .timeout(15000)
                .get();

        // 1. 解析城市名称（光明区）
        Element cityElement = doc.selectFirst("div.city-name > h1");
        if (cityElement != null) {
            weather.setLocation(cityElement.text().trim());
        }

        // 2. 解析今日天气概况（当前温度、状况）
        Element todaySummary = doc.selectFirst("div.today-weather");
        if (todaySummary != null) {
            // 当前温度
            Element currentTemp = todaySummary.selectFirst("div.temperature > span");
            if (currentTemp != null) {
                weather.setCurrentTemp(currentTemp.text() + "℃");
            }
            // 天气状况（晴/多云等）
            Element condition = todaySummary.selectFirst("div.weather > span");
            if (condition != null) {
                weather.setCondition(condition.text().trim());
            }
            // 今日温度范围（最高/最低）
            Elements tempRange = todaySummary.select("div.weather-box > div.temp > span");
            if (tempRange.size() >= 2) {
                weather.setHighTemp(tempRange.get(0).text().replace("℃", "") + "℃"); // 最高温
                weather.setLowTemp(tempRange.get(1).text().replace("℃", "") + "℃");   // 最低温
            }
            // 更新时间（墨迹天气的更新时间在页面底部，简化为当前时间）
            weather.setUpdateTime("更新于: " + java.time.LocalTime.now().getHour() + ":" + java.time.LocalTime.now().getMinute());
        }

        // 3. 解析15天预报数据
        List<DailyWeather> dailyWeathers = new ArrayList<>();
        Elements dailyElements = doc.select("div.forecast-list > ul > li"); // 15天预报列表项
        for (Element item : dailyElements) {
            // 日期（如05/20）
            Element dateElement = item.selectFirst("div.date");
            String date = dateElement != null ? dateElement.text().trim() : "";

            // 天气状况（如晴转多云）
            Element conditionElement = item.selectFirst("div.weather > span");
            String condition = conditionElement != null ? conditionElement.text().trim() : "";

            // 最高温
            Element highTempElement = item.selectFirst("div.temp > span:first-child");
            String highTemp = highTempElement != null ? highTempElement.text().replace("℃", "") + "℃" : "";

            // 最低温
            Element lowTempElement = item.selectFirst("div.temp > span:last-child");
            String lowTemp = lowTempElement != null ? lowTempElement.text().replace("℃", "") + "℃" : "";

            if (!date.isEmpty()) {
                dailyWeathers.add(new DailyWeather(date, condition, highTemp, lowTemp));
            }
        }
        weather.setDailyWeathers(dailyWeathers);

        // 4. 解析生活指数（墨迹天气的生活指数在另一个模块，简化模拟）
        List<LifeIndex> lifeIndexes = new ArrayList<>();
        Elements lifeElements = doc.select("div.life-index > ul > li");
        if (!lifeElements.isEmpty()) {
            for (Element item : lifeElements) {
                Element nameElement = item.selectFirst("div.name");
                Element descElement = item.selectFirst("div.desc");
                if (nameElement != null && descElement != null) {
                    lifeIndexes.add(new LifeIndex(nameElement.text().trim(), descElement.text().trim()));
                }
            }
        } else {
            // 若爬取不到，模拟生活指数
            lifeIndexes.add(new LifeIndex("穿衣", "建议穿薄外套+T恤"));
            lifeIndexes.add(new LifeIndex("紫外线", "中等，注意防晒"));
            lifeIndexes.add(new LifeIndex("洗车", "适宜洗车"));
            lifeIndexes.add(new LifeIndex("运动", "天气较好，适合户外运动"));
        }
        weather.setLifeIndexes(lifeIndexes);

        return weather;
    }
}
