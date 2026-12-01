package com.example.quranlearn;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.materialswitch.MaterialSwitch;
import com.google.android.material.slider.Slider;

public class SettingsActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_settings);

        MaterialSwitch swDark = findViewById(R.id.swDark), swTr = findViewById(R.id.swTranslation);
        Slider slider = findViewById(R.id.slider);
        TextView preview = findViewById(R.id.tvPreview);

        swDark.setChecked(Prefs.dark(this));
        swDark.setOnCheckedChangeListener((v, on) -> { Prefs.setDark(this, on); Prefs.applyTheme(this); });

        swTr.setChecked(Prefs.showTr(this));
        swTr.setOnCheckedChangeListener((v, on) -> Prefs.setShowTr(this, on));

        slider.setValue(Prefs.arabicSize(this));
        preview.setTextSize(Prefs.arabicSize(this));
        slider.addOnChangeListener((s, value, fromUser) -> {
            Prefs.setArabicSize(this, (int) value);
            preview.setTextSize(value);
        });

        findViewById(R.id.btnReset).setOnClickListener(v -> {
            new DbHelper(this).resetBookmarks();
            Toast.makeText(this, R.string.bookmarks_reset, Toast.LENGTH_SHORT).show();
        });
    }
}
