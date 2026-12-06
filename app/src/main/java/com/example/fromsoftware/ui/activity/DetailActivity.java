package com.example.fromsoftware.ui.activity;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.example.fromsoftware.R;
import com.example.fromsoftware.data.AppDatabase;
import com.example.fromsoftware.data.ItemEntity;

import java.util.Locale;

public class DetailActivity extends AppCompatActivity {

    private int itemId;
    private ItemEntity item;

    private ImageView detailImg;
    private TextView detailTitle;
    private TextView detailSubtitle;
    private TextView detailCategoryBadge;
    private TextView detailRating;
    private TextView detailRelease;
    private TextView detailLore;
    private Button btnFavorite;
    private Button btnShare;
    private Button btnCopy;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        Toolbar toolbar = findViewById(R.id.detail_toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }

        detailImg = findViewById(R.id.detail_img);
        detailTitle = findViewById(R.id.detail_title);
        detailSubtitle = findViewById(R.id.detail_subtitle);
        detailCategoryBadge = findViewById(R.id.detail_category_badge);
        detailRating = findViewById(R.id.detail_rating);
        detailRelease = findViewById(R.id.detail_release);
        detailLore = findViewById(R.id.detail_lore);
        btnFavorite = findViewById(R.id.btn_detail_favorite);
        btnShare = findViewById(R.id.btn_detail_share);
        btnCopy = findViewById(R.id.btn_detail_copy);

        itemId = getIntent().getIntExtra("ITEM_ID", -1);
        if (itemId != -1) {
            loadItemDetails();
        } else {
            finish();
        }
    }

    private void loadItemDetails() {
        item = AppDatabase.getInstance(this).itemDao().getItemById(itemId);
        if (item == null) {
            finish();
            return;
        }

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(item.getTitle());
        }

        detailTitle.setText(item.getTitle());
        detailSubtitle.setText(item.getSubtitle());
        detailCategoryBadge.setText(item.getCategory());
        detailRating.setText(String.format(Locale.US, "%.1f / 5.0", item.getRating()));
        detailRelease.setText(item.getReleaseYear());
        detailLore.setText(item.getDetailedDescription());

        int resId = getResources().getIdentifier(item.getImageResName(), "drawable", getPackageName());
        if (resId != 0) {
            detailImg.setImageResource(resId);
        } else {
            detailImg.setImageResource(R.drawable.img_default_item);
        }

        updateFavoriteButton();

        btnFavorite.setOnClickListener(v -> {
            boolean newFav = !item.isFavorite();
            item.setFavorite(newFav);
            AppDatabase.getInstance(this).itemDao().update(item);
            updateFavoriteButton();
            Toast.makeText(this, newFav ? R.string.msg_added_favorites : R.string.msg_removed_favorites, Toast.LENGTH_SHORT).show();
        });

        btnShare.setOnClickListener(v -> {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            String shareBody = item.getTitle() + "\n" + item.getSubtitle() + "\n\n" + item.getDetailedDescription();
            shareIntent.putExtra(Intent.EXTRA_SUBJECT, item.getTitle());
            shareIntent.putExtra(Intent.EXTRA_TEXT, shareBody);
            startActivity(Intent.createChooser(shareIntent, getString(R.string.msg_share_title)));
        });

        btnCopy.setOnClickListener(v -> {
            ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
            ClipData clip = ClipData.newPlainText("Souls Item Lore", item.getTitle() + ":\n" + item.getDetailedDescription());
            if (clipboard != null) {
                clipboard.setPrimaryClip(clip);
                Toast.makeText(this, R.string.msg_copied_clipboard, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void updateFavoriteButton() {
        if (item == null) return;
        if (item.isFavorite()) {
            btnFavorite.setText(R.string.menu_favorite);
            btnFavorite.setCompoundDrawablesWithIntrinsicBounds(R.drawable.ic_favorite, 0, 0, 0);
        } else {
            btnFavorite.setText(R.string.menu_favorite);
            btnFavorite.setCompoundDrawablesWithIntrinsicBounds(R.drawable.ic_favorite_border, 0, 0, 0);
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
