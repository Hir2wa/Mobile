package com.example.studentmanagmentsys;

import android.content.Context;
import android.content.SharedPreferences;

public class ThemeManager {
    private static final String PREF_NAME = "theme_prefs";
    private static final String KEY_THEME = "current_theme";
    
    public static final int THEME_LIGHT = 0;
    public static final int THEME_DARK = 1;
    
    private static ThemeManager instance;
    private SharedPreferences prefs;
    
    private ThemeManager(Context context) {
        prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }
    
    public static ThemeManager getInstance(Context context) {
        if (instance == null) {
            instance = new ThemeManager(context);
        }
        return instance;
    }
    
    public void setTheme(int theme) {
        prefs.edit().putInt(KEY_THEME, theme).apply();
    }
    
    public int getCurrentTheme() {
        return prefs.getInt(KEY_THEME, THEME_LIGHT);
    }
    
    public boolean isDarkTheme() {
        return getCurrentTheme() == THEME_DARK;
    }
    
    public void toggleTheme() {
        setTheme(isDarkTheme() ? THEME_LIGHT : THEME_DARK);
    }
}
