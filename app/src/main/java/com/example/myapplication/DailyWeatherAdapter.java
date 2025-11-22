package com.example.myapplication;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

// 15天预报列表适配器：将DailyWeather数据绑定到RecyclerView
public class DailyWeatherAdapter extends RecyclerView.Adapter<DailyWeatherAdapter.ViewHolder> {

    // 存储15天预报数据的列表
    private List<DailyWeather> mDailyWeatherList;

    // 构造方法：接收外部传入的数据源
    public DailyWeatherAdapter(List<DailyWeather> dailyWeatherList) {
        mDailyWeatherList = dailyWeatherList;
    }

    // 创建ViewHolder（加载列表项布局）
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // 加载item_daily_weather.xml布局
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_daily_weather, parent, false);
        return new ViewHolder(view);
    }

    // 绑定数据到ViewHolder（将单个DailyWeather数据显示到列表项）
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        DailyWeather dailyWeather = mDailyWeatherList.get(position);
        // 绑定日期、天气状况、最高温、最低温
        holder.tvDate.setText(dailyWeather.getDate());
        holder.tvCondition.setText(dailyWeather.getCondition());
        holder.tvHighTemp.setText(dailyWeather.getHighTemp());
        holder.tvLowTemp.setText(dailyWeather.getLowTemp());
    }

    // 获取列表项数量（数据源的大小）
    @Override
    public int getItemCount() {
        return mDailyWeatherList.size();
    }

    // ViewHolder：缓存列表项的控件，避免重复findViewById
    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvDate, tvCondition, tvHighTemp, tvLowTemp;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            // 绑定item_daily_weather.xml中的控件ID
            tvDate = itemView.findViewById(R.id.tv_date);
            tvCondition = itemView.findViewById(R.id.tv_condition);
            tvHighTemp = itemView.findViewById(R.id.tv_high_temp);
            tvLowTemp = itemView.findViewById(R.id.tv_low_temp);
        }
    }
}
