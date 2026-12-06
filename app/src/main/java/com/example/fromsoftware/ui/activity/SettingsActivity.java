package com.example.fromsoftware.ui.activity;

import android.os.Bundle;
import android.widget.RadioGroup;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.example.fromsoftware.R;
import com.example.fromsoftware.data.PreferenceManager;

public class SettingsActivity extends AppCompatActivity {

    private PreferenceManager prefManager;
    private RadioGroup rgTheme;
    private RadioGroup rgFont;
    private RadioGroup rgView;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        Toolbar toolbar = findViewById(R.id.settings_toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
            getSupportActionBar().setTitle(R.string.title_settings);
        }

        prefManager = new PreferenceManager(this);

        rgTheme = findViewById(R.id.rg_settings_theme);
        rgFont = findViewById(R.id.rg_settings_font);
        rgView = findViewById(R.id.rg_settings_view);

        loadCurrentPreferences();
        setupListeners();
    }

    private void loadCurrentPreferences() {
        // Theme
        String currentTheme = prefManager.getTheme();
        if ("light".equals(currentTheme)) {
            rgTheme.check(R.id.rb_theme_light);
        } else if ("system".equals(currentTheme)) {
            rgTheme.check(R.id.rb_theme_system);
        } else {
            rgTheme.check(R.id.rb_theme_dark);
        }

        // Font
        String currentFont = prefManager.getFontSize();
        if ("small".equals(currentFont)) {
            rgFont.check(R.id.rb_font_small);
        } else if ("large".equals(currentFont)) {
            rgFont.check(R.id.rb_font_large);
        } else {
            rgFont.check(R.id.rb_font_medium);
        }

        // View Mode
        if (prefManager.isGridView()) {
            rgView.check(R.id.rb_view_grid);
        } else {
            rgView.check(R.id.rb_view_list);
        }
    }

    private void setupListeners() {
        rgTheme.setOnCheckedChangeListener((group, checkedId) -> {
            String theme = "dark";
            if (checkedId == R.id.rb_theme_light) theme = "light";
            else if (checkedId == R.id.rb_theme_system) theme = "system";

            if (!theme.equals(prefManager.getTheme())) {
                prefManager.setTheme(theme);
                recreate();
            }
        });

        rgFont.setOnCheckedChangeListener((group, checkedId) -> {
            String font = "medium";
            if (checkedId == R.id.rb_font_small) font = "small";
            else if (checkedId == R.id.rb_font_large) font = "large";

            prefManager.setFontSize(font);
        });

        rgView.setOnCheckedChangeListener((group, checkedId) -> {
            boolean isGrid = checkedId == R.id.rb_view_grid;
            prefManager.setGridView(isGrid);
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
