package com.example.quranlearn;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

/** Local SQLite database: tables surah, ayah, bookmark. Seeded from SeedData on first run. */
public class DbHelper extends SQLiteOpenHelper {
    public static class Surah { public int id, count; public String ar, en, meaning; }
    public static class Ayah { public int surahId, no; public String ar, tr; }

    public DbHelper(Context c) { super(c, "quran_learn.db", null, 1); }

    @Override public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE surah(id INTEGER PRIMARY KEY, name_ar TEXT, name_en TEXT, meaning TEXT, ayah_count INTEGER)");
        db.execSQL("CREATE TABLE ayah(id INTEGER PRIMARY KEY AUTOINCREMENT, surah_id INTEGER, ayah_no INTEGER, arabic TEXT, translation TEXT)");
        db.execSQL("CREATE TABLE bookmark(surah_id INTEGER PRIMARY KEY)");
        for (int i = 0; i < SeedData.SURAHS.length; i++) {
            String[] s = SeedData.SURAHS[i];
            int sid = Integer.parseInt(s[0]);
            ContentValues v = new ContentValues();
            v.put("id", sid); v.put("name_ar", s[1]); v.put("name_en", s[2]); v.put("meaning", s[3]);
            v.put("ayah_count", SeedData.AYAHS[i].length);
            db.insert("surah", null, v);
            for (int j = 0; j < SeedData.AYAHS[i].length; j++) {
                ContentValues a = new ContentValues();
                a.put("surah_id", sid); a.put("ayah_no", j + 1);
                a.put("arabic", SeedData.AYAHS[i][j][0]); a.put("translation", SeedData.AYAHS[i][j][1]);
                db.insert("ayah", null, a);
            }
        }
        defaultBookmarks(db);
    }

    @Override public void onUpgrade(SQLiteDatabase db, int o, int n) {
        db.execSQL("DROP TABLE IF EXISTS surah"); db.execSQL("DROP TABLE IF EXISTS ayah"); db.execSQL("DROP TABLE IF EXISTS bookmark");
        onCreate(db);
    }

    private void defaultBookmarks(SQLiteDatabase db) { // "last 2" Surahs
        db.execSQL("INSERT OR IGNORE INTO bookmark(surah_id) VALUES (113),(114)");
    }

    public List<Surah> surahs(boolean onlyBookmarked) {
        String sql = "SELECT id,name_ar,name_en,meaning,ayah_count FROM surah"
                + (onlyBookmarked ? " WHERE id IN (SELECT surah_id FROM bookmark)" : "") + " ORDER BY id";
        List<Surah> l = new ArrayList<>();
        try (Cursor c = getReadableDatabase().rawQuery(sql, null)) {
            while (c.moveToNext()) {
                Surah s = new Surah();
                s.id = c.getInt(0); s.ar = c.getString(1); s.en = c.getString(2); s.meaning = c.getString(3); s.count = c.getInt(4);
                l.add(s);
            }
        }
        return l;
    }

    public Surah surah(int id) {
        for (Surah s : surahs(false)) if (s.id == id) return s;
        return null;
    }

    public List<Ayah> ayahs(int surahId) {
        List<Ayah> l = new ArrayList<>();
        try (Cursor c = getReadableDatabase().rawQuery(
                "SELECT surah_id,ayah_no,arabic,translation FROM ayah WHERE surah_id=? ORDER BY ayah_no",
                new String[]{String.valueOf(surahId)})) {
            while (c.moveToNext()) {
                Ayah a = new Ayah();
                a.surahId = c.getInt(0); a.no = c.getInt(1); a.ar = c.getString(2); a.tr = c.getString(3);
                l.add(a);
            }
        }
        return l;
    }

    public boolean isBookmarked(int id) {
        try (Cursor c = getReadableDatabase().rawQuery("SELECT 1 FROM bookmark WHERE surah_id=?", new String[]{String.valueOf(id)})) {
            return c.moveToFirst();
        }
    }

    /** @return true if the Surah is bookmarked after the call */
    public boolean toggleBookmark(int id) {
        SQLiteDatabase db = getWritableDatabase();
        if (isBookmarked(id)) { db.delete("bookmark", "surah_id=?", new String[]{String.valueOf(id)}); return false; }
        ContentValues v = new ContentValues(); v.put("surah_id", id);
        db.insert("bookmark", null, v);
        return true;
    }

    public void resetBookmarks() {
        SQLiteDatabase db = getWritableDatabase();
        db.delete("bookmark", null, null);
        defaultBookmarks(db);
    }
}
