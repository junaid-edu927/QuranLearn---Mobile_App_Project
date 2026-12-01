package com.example.quranlearn;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;

/** Arabic text (+ English translation) of one Surah, read from the local database. */
public class SurahDetailActivity extends AppCompatActivity {
    private DbHelper db;
    private int id;
    private MaterialButton btn;

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_surah_detail);
        db = new DbHelper(this);
        id = getIntent().getIntExtra("id", 114);
        DbHelper.Surah s = db.surah(id);
        ((TextView) findViewById(R.id.tvTitle)).setText(s.id + ". " + s.en + " (" + s.meaning + ")");
        ((TextView) findViewById(R.id.tvTitleAr)).setText(s.ar);

        btn = findViewById(R.id.btnBookmark);
        refreshButton();
        btn.setOnClickListener(v -> { db.toggleBookmark(id); refreshButton(); });

        LinearLayout list = findViewById(R.id.list);
        boolean showTr = Prefs.showTr(this);
        int size = Prefs.arabicSize(this);
        for (DbHelper.Ayah a : db.ayahs(id)) {
            View row = getLayoutInflater().inflate(R.layout.item_ayah, list, false);
            ((TextView) row.findViewById(R.id.tvNo)).setText(getString(R.string.ayah_no, a.no));
            TextView ar = row.findViewById(R.id.tvArabic);
            ar.setText(a.ar);
            ar.setTextSize(size);
            TextView tr = row.findViewById(R.id.tvTranslation);
            tr.setText(a.tr);
            tr.setVisibility(showTr ? View.VISIBLE : View.GONE);
            list.addView(row);
        }
    }

    private void refreshButton() { btn.setText(db.isBookmarked(id) ? R.string.bookmarked : R.string.bookmark); }
}
