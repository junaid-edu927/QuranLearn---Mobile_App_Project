package com.example.quranlearn;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;

/** Shows the 10 Surahs, or only bookmarked Surahs when started with extra mode="bookmarks". */
public class SurahListActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_list);
    }

    @Override protected void onResume() { // refresh after returning from the detail screen
        super.onResume();
        boolean bm = "bookmarks".equals(getIntent().getStringExtra("mode"));
        ((TextView) findViewById(R.id.tvHeading)).setText(bm ? R.string.bookmarks_title : R.string.surahs_title);
        LinearLayout list = findViewById(R.id.list);
        list.removeAllViews();
        List<DbHelper.Surah> data = new DbHelper(this).surahs(bm);
        findViewById(R.id.tvEmpty).setVisibility(data.isEmpty() ? View.VISIBLE : View.GONE);
        for (DbHelper.Surah s : data) {
            View row = getLayoutInflater().inflate(R.layout.item_surah, list, false);
            ((TextView) row.findViewById(R.id.tvNum)).setText(String.valueOf(s.id));
            ((TextView) row.findViewById(R.id.tvNameEn)).setText(s.en + " – " + s.meaning);
            ((TextView) row.findViewById(R.id.tvInfo)).setText(getString(R.string.ayah_count, s.count));
            ((TextView) row.findViewById(R.id.tvNameAr)).setText(s.ar);
            row.setOnClickListener(v -> {
                Intent i = new Intent(this, SurahDetailActivity.class);
                i.putExtra("id", s.id);
                startActivity(i);
            });
            list.addView(row);
        }
    }
}
