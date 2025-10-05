package com.example.studentmanagmentsys;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ThemeActivity extends AppCompatActivity {
    private LinearLayout mainLayout;
    private TextView textViewTitle, textViewDescription;
    private Button buttonLightTheme, buttonDarkTheme, buttonApplyTheme, buttonBack;
    private ThemeManager themeManager;
    private int selectedTheme = ThemeManager.THEME_LIGHT;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_theme);

        // Initialize views
        mainLayout = findViewById(R.id.mainLayout);
        textViewTitle = findViewById(R.id.textViewTitle);
        textViewDescription = findViewById(R.id.textViewDescription);
        buttonLightTheme = findViewById(R.id.buttonLightTheme);
        buttonDarkTheme = findViewById(R.id.buttonDarkTheme);
        buttonApplyTheme = findViewById(R.id.buttonApplyTheme);
        buttonBack = findViewById(R.id.buttonBack);

        // Initialize theme manager
        themeManager = ThemeManager.getInstance(this);
        selectedTheme = themeManager.getCurrentTheme();

        setupClickListeners();
        updateThemePreview();
    }

    private void setupClickListeners() {
        buttonLightTheme.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                selectedTheme = ThemeManager.THEME_LIGHT;
                updateThemePreview();
            }
        });

        buttonDarkTheme.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                selectedTheme = ThemeManager.THEME_DARK;
                updateThemePreview();
            }
        });

        buttonApplyTheme.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                applyTheme();
            }
        });

        buttonBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private void updateThemePreview() {
        if (selectedTheme == ThemeManager.THEME_LIGHT) {
            // Light theme preview
            mainLayout.setBackgroundColor(Color.WHITE);
            textViewTitle.setTextColor(Color.BLACK);
            textViewDescription.setTextColor(Color.parseColor("#666666"));
            buttonLightTheme.setBackgroundColor(Color.parseColor("#4CAF50"));
            buttonDarkTheme.setBackgroundColor(Color.parseColor("#E0E0E0"));
            textViewDescription.setText("Light theme provides a clean, bright interface that's easy on the eyes during daytime use.");
        } else {
            // Dark theme preview
            mainLayout.setBackgroundColor(Color.parseColor("#303030"));
            textViewTitle.setTextColor(Color.WHITE);
            textViewDescription.setTextColor(Color.parseColor("#CCCCCC"));
            buttonLightTheme.setBackgroundColor(Color.parseColor("#E0E0E0"));
            buttonDarkTheme.setBackgroundColor(Color.parseColor("#4CAF50"));
            textViewDescription.setText("Dark theme reduces eye strain and saves battery on OLED displays. Perfect for low-light environments.");
        }
    }

    private void applyTheme() {
        themeManager.setTheme(selectedTheme);
        
        // Show success message
        String themeName = selectedTheme == ThemeManager.THEME_LIGHT ? "Light" : "Dark";
        textViewDescription.setText("✅ " + themeName + " theme applied successfully!\n\nRestart the app to see the full theme changes.");
        
        // Update button text
        buttonApplyTheme.setText("✅ Theme Applied");
        buttonApplyTheme.setBackgroundColor(Color.parseColor("#4CAF50"));
    }
}
