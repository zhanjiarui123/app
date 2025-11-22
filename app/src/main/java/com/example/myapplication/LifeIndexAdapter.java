package com.example.myapplication;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

// 生活指数列表适配器：将LifeIndex数据绑定到RecyclerView
public class LifeIndexAdapter extends RecyclerView.Adapter<LifeIndexAdapter.ViewHolder> {

    // 存储生活指数数据的列表
    private List<LifeIndex> mLifeIndexList;

    // 构造方法：接收外部传入的数据源
    public LifeIndexAdapter(List<LifeIndex> lifeIndexList) {
        mLifeIndexList = lifeIndexList;
    }

    // 创建ViewHolder（加载列表项布局）
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // 加载item_life_index.xml布局
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_life_index, parent, false);
        return new ViewHolder(view);
    }

    // 绑定数据到ViewHolder（将单个LifeIndex数据显示到列表项）
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        LifeIndex lifeIndex = mLifeIndexList.get(position);
        // 绑定指数名称和指数建议
        holder.tvIndexName.setText(lifeIndex.getName());
        holder.tvIndexValue.setText(lifeIndex.getValue());
    }

    // 获取列表项数量（数据源的大小）
    @Override
    public int getItemCount() {
        return mLifeIndexList.size();
    }

    // ViewHolder：缓存列表项的控件
    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvIndexName, tvIndexValue;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            // 绑定item_life_index.xml中的控件ID
            tvIndexName = itemView.findViewById(R.id.tv_index_name);
            tvIndexValue = itemView.findViewById(R.id.tv_index_value);
        }
    }
}