package com.example.fromsoftware.ui.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.fromsoftware.R;
import com.example.fromsoftware.data.AppDatabase;
import com.example.fromsoftware.data.ItemEntity;
import com.example.fromsoftware.ui.activity.DetailActivity;

import java.util.ArrayList;
import java.util.List;

public class ItemAdapter extends RecyclerView.Adapter<ItemAdapter.ItemViewHolder> {

    private final Context context;
    private List<ItemEntity> items = new ArrayList<>();
    private final boolean isGrid;
    private OnItemLongClickListener longClickListener;
    private int selectedPosition = -1;

    public interface OnItemLongClickListener {
        void onItemLongClick(ItemEntity item, int position, View view);
    }

    public ItemAdapter(Context context, boolean isGrid) {
        this.context = context;
        this.isGrid = isGrid;
    }

    public void setOnItemLongClickListener(OnItemLongClickListener listener) {
        this.longClickListener = listener;
    }

    public void setItems(List<ItemEntity> newItems) {
        this.items = newItems != null ? newItems : new ArrayList<>();
        notifyDataSetChanged();
    }

    public ItemEntity getItemAt(int position) {
        if (position >= 0 && position < items.size()) {
            return items.get(position);
        }
        return null;
    }

    public int getSelectedPosition() {
        return selectedPosition;
    }

    @NonNull
    @Override
    public ItemViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        int layoutId = isGrid ? R.layout.item_card_grid : R.layout.item_card_list;
        View view = LayoutInflater.from(context).inflate(layoutId, parent, false);
        return new ItemViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ItemViewHolder holder, int position) {
        ItemEntity item = items.get(position);

        holder.tvTitle.setText(item.getTitle());
        holder.tvSubtitle.setText(item.getSubtitle());
        holder.tvShortDesc.setText(item.getShortDescription());

        // Dynamic drawable resolution
        int resId = context.getResources().getIdentifier(item.getImageResName(), "drawable", context.getPackageName());
        if (resId != 0) {
            holder.imgItem.setImageResource(resId);
        } else {
            holder.imgItem.setImageResource(R.drawable.img_default_item);
        }

        // Favorite status
        holder.btnFavorite.setImageResource(item.isFavorite() ? R.drawable.ic_favorite : R.drawable.ic_favorite_border);
        holder.btnFavorite.setOnClickListener(v -> {
            boolean newFav = !item.isFavorite();
            item.setFavorite(newFav);
            AppDatabase.getExecutor().execute(() -> {
                AppDatabase.getInstance(context).itemDao().update(item);
            });
            holder.btnFavorite.setImageResource(newFav ? R.drawable.ic_favorite : R.drawable.ic_favorite_border);
        });

        // Item Click -> DetailActivity
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, DetailActivity.class);
            intent.putExtra("ITEM_ID", item.getId());
            context.startActivity(intent);
        });

        // Item Long Click -> Context Menu
        holder.itemView.setOnLongClickListener(v -> {
            selectedPosition = holder.getAdapterPosition();
            if (longClickListener != null) {
                longClickListener.onItemLongClick(item, selectedPosition, v);
            }
            v.showContextMenu();
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    public static class ItemViewHolder extends RecyclerView.ViewHolder implements View.OnCreateContextMenuListener {
        ImageView imgItem;
        TextView tvTitle;
        TextView tvSubtitle;
        TextView tvShortDesc;
        ImageButton btnFavorite;

        public ItemViewHolder(@NonNull View itemView) {
            super(itemView);
            imgItem = itemView.findViewById(R.id.img_item);
            tvTitle = itemView.findViewById(R.id.tv_item_title);
            tvSubtitle = itemView.findViewById(R.id.tv_item_subtitle);
            tvShortDesc = itemView.findViewById(R.id.tv_item_short_desc);
            btnFavorite = itemView.findViewById(R.id.btn_favorite);

            itemView.setOnCreateContextMenuListener(this);
        }

        @Override
        public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
            // Context menu is populated in activity/fragment or using MenuInflater
        }
    }
}
