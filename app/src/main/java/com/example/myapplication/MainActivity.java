package com.example.myapplication;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.io.IOException;

public class MainActivity extends AppCompatActivity {
    private Weather mWeather;
    private TextView tvLocation, tvUpdateTime, tvCurrentTemp, tvCondition, tvTodayTempRange;
    private RecyclerView rvDailyWeather, rvLifeIndex;
    private Handler mainHandler = new Handler(Looper.getMainLooper()); // 主线程Handler

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 初始化控件
        initViews();

        // 爬取墨迹天气数据
        crawlMojiWeatherData();
    }

    // 初始化控件
    private void initViews() {
        tvLocation = findViewById(R.id.tv_location);
        tvUpdateTime = findViewById(R.id.tv_update_time);
        tvCurrentTemp = findViewById(R.id.tv_current_temp);
        tvCondition = findViewById(R.id.tv_condition);
        tvTodayTempRange = findViewById(R.id.tv_today_temp_range);
        rvDailyWeather = findViewById(R.id.rv_daily_weather);
        rvLifeIndex = findViewById(R.id.rv_life_index);

        // 设置RecyclerView布局管理器
        rvDailyWeather.setLayoutManager(new LinearLayoutManager(this));
        rvLifeIndex.setLayoutManager(new LinearLayoutManager(this));
    }

    // 爬取墨迹天气数据（子线程执行）
    private void crawlMojiWeatherData() {
        new Thread(() -> {
            try {
                // 调用墨迹天气爬虫方法
                mWeather = WeatherCrawler.crawlMojiWeather();

                // 主线程更新UI
                mainHandler.post(this::bindWeatherData);
            } catch (IOException e) {
                e.printStackTrace();
                // 提示爬取失败
                mainHandler.post(() -> Toast.makeText(MainActivity.this, "爬取墨迹天气失败！", Toast.LENGTH_SHORT).show());
            }
        }).start();
    }

    // 绑定数据到UI
    private void bindWeatherData() {
        // 基本天气信息
        tvLocation.setText(mWeather.getLocation());
        tvUpdateTime.setText(mWeather.getUpdateTime());
        tvCurrentTemp.setText(mWeather.getCurrentTemp());
        tvCondition.setText(mWeather.getCondition());
        tvTodayTempRange.setText("今日: " + mWeather.getLowTemp() + " ~ " + mWeather.getHighTemp());

        // 15天预报列表
        DailyWeatherAdapter dailyAdapter = new DailyWeatherAdapter(mWeather.getDailyWeathers());
        rvDailyWeather.setAdapter(dailyAdapter);

        // 生活指数列表
        LifeIndexAdapter lifeAdapter = new LifeIndexAdapter(mWeather.getLifeIndexes());
        rvLifeIndex.setAdapter(lifeAdapter);
    }
}