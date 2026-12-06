package com.example.fromsoftware.ui.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.fromsoftware.R;
import com.example.fromsoftware.data.ItemEntity;
import com.example.fromsoftware.ui.activity.DetailActivity;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class CarouselAdapter extends RecyclerView.Adapter<CarouselAdapter.CarouselViewHolder> {

    private final Context context;
    private List<ItemEntity> items = new ArrayList<>();

    public CarouselAdapter(Context context) {
        this.context = context;
    }

    public void setItems(List<ItemEntity> newItems) {
        this.items = newItems != null ? newItems : new ArrayList<>();
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public CarouselViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_card_carousel, parent, false);
        return new CarouselViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CarouselViewHolder holder, int position) {
        ItemEntity item = items.get(position);

        holder.tvTitle.setText(item.getTitle());
        holder.tvSubtitle.setText(item.getSubtitle());
        holder.tvRating.setText(String.format(Locale.US, "%.1f ★", item.getRating()));

        int resId = context.getResources().getIdentifier(item.getImageResName(), "drawable", context.getPackageName());
        if (resId != 0) {
            holder.imgItem.setImageResource(resId);
        } else {
            holder.imgItem.setImageResource(R.drawable.img_default_item);
        }

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, DetailActivity.class);
            intent.putExtra("ITEM_ID", item.getId());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    public static class CarouselViewHolder extends RecyclerView.ViewHolder {
        ImageView imgItem;
        TextView tvTitle;
        TextView tvSubtitle;
        TextView tvRating;

        public CarouselViewHolder(@NonNull View itemView) {
            super(itemView);
            imgItem = itemView.findViewById(R.id.img_item);
            tvTitle = itemView.findViewById(R.id.tv_item_title);
            tvSubtitle = itemView.findViewById(R.id.tv_item_subtitle);
            tvRating = itemView.findViewById(R.id.tv_rating_badge);
        }
    }
}
