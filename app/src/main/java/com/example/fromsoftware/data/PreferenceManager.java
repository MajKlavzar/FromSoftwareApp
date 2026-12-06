package com.example.fromsoftware.data;

import android.content.Context;
import android.content.SharedPreferences;

import androidx.appcompat.app.AppCompatDelegate;

public class PreferenceManager {

    private static final String PREF_NAME = "fromsoftware_prefs";
    private static final String KEY_THEME = "pref_theme";
    private static final String KEY_FONT_SIZE = "pref_font_size";
    private static final String KEY_VIEW_MODE = "pref_view_mode"; // "list" or "grid"
    private static final String KEY_SORT_ORDER = "pref_sort_order"; // "title_asc", "title_desc", "rating"

    private final SharedPreferences prefs;

    public PreferenceManager(Context context) {
        prefs = context.getApplicationContext().getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public String getTheme() {
        return prefs.getString(KEY_THEME, "dark");
    }

    public void setTheme(String theme) {
        prefs.edit().putString(KEY_THEME, theme).apply();
        applyTheme(theme);
    }

    public static void applyTheme(String theme) {
        switch (theme) {
            case "light":
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
                break;
            case "system":
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM);
                break;
            case "dark":
            default:
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
                break;
        }
    }

    public String getFontSize() {
        return prefs.getString(KEY_FONT_SIZE, "medium");
    }

    public void setFontSize(String fontSize) {
        prefs.edit().putString(KEY_FONT_SIZE, fontSize).apply();
    }

    public boolean isGridView() {
        return "grid".equals(prefs.getString(KEY_VIEW_MODE, "list"));
    }

    public void setGridView(boolean isGrid) {
        prefs.edit().putString(KEY_VIEW_MODE, isGrid ? "grid" : "list").apply();
    }

    public String getSortOrder() {
        return prefs.getString(KEY_SORT_ORDER, "title_asc");
    }

    public void setSortOrder(String sortOrder) {
        prefs.edit().putString(KEY_SORT_ORDER, sortOrder).apply();
    }
}
