package com.example.fromsoftware.ui.activity;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.example.fromsoftware.R;
import com.example.fromsoftware.data.AppDatabase;
import com.example.fromsoftware.data.ItemEntity;
import com.google.android.material.textfield.TextInputEditText;

public class AddEditItemActivity extends AppCompatActivity {

    public static final String EXTRA_ITEM_ID = "EXTRA_ITEM_ID";

    private int editItemId = -1;
    private ItemEntity existingItem = null;

    private TextInputEditText etTitle;
    private Spinner spinnerCategory;
    private TextInputEditText etSubtitle;
    private TextInputEditText etShortDesc;
    private TextInputEditText etDetailedDesc;
    private RadioGroup rgRating;
    private CheckBox cbFavorite;
    private Button btnSave;
    private Button btnCancel;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_item);

        Toolbar toolbar = findViewById(R.id.form_toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }

        etTitle = findViewById(R.id.et_form_title);
        spinnerCategory = findViewById(R.id.spinner_category);
        etSubtitle = findViewById(R.id.et_form_subtitle);
        etShortDesc = findViewById(R.id.et_form_short_desc);
        etDetailedDesc = findViewById(R.id.et_form_detailed_desc);
        rgRating = findViewById(R.id.rg_rating);
        cbFavorite = findViewById(R.id.cb_form_favorite);
        btnSave = findViewById(R.id.btn_form_save);
        btnCancel = findViewById(R.id.btn_form_cancel);

        setupSpinner();

        if (getIntent().hasExtra(EXTRA_ITEM_ID)) {
            editItemId = getIntent().getIntExtra(EXTRA_ITEM_ID, -1);
            if (editItemId != -1) {
                existingItem = AppDatabase.getInstance(this).itemDao().getItemById(editItemId);
            }
        }

        if (existingItem != null) {
            if (getSupportActionBar() != null) {
                getSupportActionBar().setTitle(R.string.title_edit_item);
            }
            populateForm(existingItem);
        } else {
            if (getSupportActionBar() != null) {
                getSupportActionBar().setTitle(R.string.title_add_item);
            }
        }

        btnSave.setOnClickListener(v -> saveItem());
        btnCancel.setOnClickListener(v -> finish());
    }

    private void setupSpinner() {
        String[] categories = new String[]{
                getString(R.string.category_games),
                getString(R.string.category_bosses),
                getString(R.string.category_weapons)
        };
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, categories);
        spinnerCategory.setAdapter(adapter);
    }

    private void populateForm(ItemEntity item) {
        etTitle.setText(item.getTitle());
        etSubtitle.setText(item.getSubtitle());
        etShortDesc.setText(item.getShortDescription());
        etDetailedDesc.setText(item.getDetailedDescription());
        cbFavorite.setChecked(item.isFavorite());

        // Category Spinner selection
        String category = item.getCategory();
        if ("Games".equals(category)) {
            spinnerCategory.setSelection(0);
        } else if ("Bosses".equals(category)) {
            spinnerCategory.setSelection(1);
        } else {
            spinnerCategory.setSelection(2);
        }

        // Rating Selection
        float rating = item.getRating();
        if (rating <= 1.5f) rgRating.check(R.id.rb_star_1);
        else if (rating <= 2.5f) rgRating.check(R.id.rb_star_2);
        else if (rating <= 3.5f) rgRating.check(R.id.rb_star_3);
        else if (rating <= 4.5f) rgRating.check(R.id.rb_star_4);
        else rgRating.check(R.id.rb_star_5);
    }

    private void saveItem() {
        String title = etTitle.getText() != null ? etTitle.getText().toString().trim() : "";
        String subtitle = etSubtitle.getText() != null ? etSubtitle.getText().toString().trim() : "";
        String shortDesc = etShortDesc.getText() != null ? etShortDesc.getText().toString().trim() : "";
        String detailedDesc = etDetailedDesc.getText() != null ? etDetailedDesc.getText().toString().trim() : "";
        String selectedCategory = (String) spinnerCategory.getSelectedItem();
        boolean isFav = cbFavorite.isChecked();

        // Validation
        if (title.isEmpty()) {
            etTitle.setError(getString(R.string.error_required_fields));
            Toast.makeText(this, R.string.error_required_fields, Toast.LENGTH_SHORT).show();
            return;
        }
        if (shortDesc.isEmpty()) {
            etShortDesc.setError(getString(R.string.error_required_fields));
            Toast.makeText(this, R.string.error_required_fields, Toast.LENGTH_SHORT).show();
            return;
        }

        float rating = 5.0f;
        int checkedRbId = rgRating.getCheckedRadioButtonId();
        if (checkedRbId == R.id.rb_star_1) rating = 1.0f;
        else if (checkedRbId == R.id.rb_star_2) rating = 2.0f;
        else if (checkedRbId == R.id.rb_star_3) rating = 3.0f;
        else if (checkedRbId == R.id.rb_star_4) rating = 4.0f;
        else if (checkedRbId == R.id.rb_star_5) rating = 5.0f;

        String imageResName = "img_default_item";
        if ("Games".equals(selectedCategory)) imageResName = "img_dark_souls";
        else if ("Bosses".equals(selectedCategory)) imageResName = "img_boss_malenia";
        else if ("Weapons & Items".equals(selectedCategory)) imageResName = "img_weapon_moonlight";

        if (existingItem != null) {
            existingItem.setTitle(title);
            existingItem.setSubtitle(subtitle);
            existingItem.setCategory(selectedCategory);
            existingItem.setShortDescription(shortDesc);
            existingItem.setDetailedDescription(detailedDesc.isEmpty() ? shortDesc : detailedDesc);
            existingItem.setRating(rating);
            existingItem.setFavorite(isFav);

            AppDatabase.getInstance(this).itemDao().update(existingItem);
            Toast.makeText(this, R.string.msg_item_updated, Toast.LENGTH_SHORT).show();
        } else {
            ItemEntity newItem = new ItemEntity(
                    title,
                    subtitle.isEmpty() ? selectedCategory : subtitle,
                    selectedCategory,
                    shortDesc,
                    detailedDesc.isEmpty() ? shortDesc : detailedDesc,
                    imageResName,
                    rating,
                    "2024",
                    isFav
            );
            AppDatabase.getInstance(this).itemDao().insert(newItem);
            Toast.makeText(this, R.string.msg_item_saved, Toast.LENGTH_SHORT).show();
        }

        setResult(RESULT_OK);
        finish();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
