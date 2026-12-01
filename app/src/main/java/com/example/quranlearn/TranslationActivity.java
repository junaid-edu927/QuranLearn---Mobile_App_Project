package com.example.quranlearn;

import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

/** English translation of all 10 Surahs, loaded from the local database. */
public class TranslationActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_list);
        ((TextView) findViewById(R.id.tvHeading)).setText(R.string.translation_title);
        LinearLayout list = findViewById(R.id.list);
        DbHelper db = new DbHelper(this);
        for (DbHelper.Surah s : db.surahs(false)) {
            add(list, s.id + ". " + s.en + " – " + s.meaning, R.style.App_Heading, 20);
            for (DbHelper.Ayah a : db.ayahs(s.id)) add(list, a.no + ". " + a.tr, R.style.App_Text, 6);
        }
    }

    private void add(LinearLayout parent, String text, int style, int topDp) {
        float d = getResources().getDisplayMetrics().density;
        TextView v = new TextView(this);
        v.setTextAppearance(style);
        v.setText(text);
        v.setPadding((int) (8 * d), (int) (topDp * d), (int) (8 * d), 0);
        parent.addView(v);
    }
}
