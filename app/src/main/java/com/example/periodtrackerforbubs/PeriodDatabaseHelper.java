package com.example.periodtrackerforbubs;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.content.ContentValues;
import android.database.Cursor;

import java.time.LocalDate;
import java.util.ArrayList;

public class PeriodDatabaseHelper extends SQLiteOpenHelper {
    public PeriodDatabaseHelper(Context context){
        super(context, "period_tracker.db",null,4);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL( "CREATE TABLE period_days(" +
            "date TEXT PRIMARY KEY,"
                + "flow_level INTEGER" +
            ")");
        db.execSQL("CREATE TABLE emotional_entries (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "date TEXT NOT NULL," +
                "emotion TEXT NOT NULL," +
                "timestamp INTEGER NOT NULL" +
                ")");
    }
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if(oldVersion < 4){
            db.execSQL("CREATE TABLE IF NOT EXISTS emotional_entries (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "date TEXT NOT NULL," +
                    "emotion TEXT NOT NULL," +
                    "timestamp INTEGER NOT NULL" +
                    ")");
        }
    }

    //Methods//
    public void addPeriodDay(LocalDate date, int flowLevel){
        String dateStringFormat = date.toString();
        ContentValues contentValues = new ContentValues();
        contentValues.put("date",dateStringFormat);
        contentValues.put("flow_level",flowLevel);
        SQLiteDatabase db = getWritableDatabase();
        db.insertWithOnConflict("period_days", null, contentValues,
                SQLiteDatabase.CONFLICT_REPLACE);
    }
    public void removePeriodDay(LocalDate date){
        String dateStringFormat = date.toString();
        SQLiteDatabase db = getWritableDatabase();
        db.delete("period_days", "date = ?", new String[]{dateStringFormat});
    }
    public int getFlowLevel(LocalDate date){
        SQLiteDatabase db = getReadableDatabase();
        String dateStringFormat = date.toString();
        Cursor cursor = db.query("period_days",new String[]{"flow_level"}, "date = ?",
                new String[]{dateStringFormat},null,null,null);
        try{
            if(cursor.moveToFirst()) {
                return cursor.getInt(0);
            }else {
                return 0;
            }
        }finally {
            cursor.close();
        }
    }
    public void addEmotion(LocalDate date, String emotion){
        String dateStringFormat = date.toString();
        long currentTimestamp = System.currentTimeMillis();
        ContentValues contentValues = new ContentValues();
        contentValues.put("date", dateStringFormat);
        contentValues.put("emotion", emotion);
        contentValues.put("timestamp", currentTimestamp);
        SQLiteDatabase db = getWritableDatabase();
        db.insert("emotional_entries", null, contentValues);

    }
    public ArrayList<EmotionEntry> getEmotionsForDate(LocalDate date){
        SQLiteDatabase db = getReadableDatabase();
        String dateStringFormat = date.toString();
        Cursor cursor = db.query("emotional_entries", new String[]{"id", "emotion","timestamp"}, "date = ?",
                new String[]{dateStringFormat}, null, null, "timestamp ASC");
        ArrayList<EmotionEntry> emotionsArrayList = new ArrayList<>();
        try{
            if(cursor.moveToFirst()) {
                EmotionEntry emotionEntry = new EmotionEntry(cursor.getLong(0),cursor.getString(1),cursor.getLong(2));
                emotionsArrayList.add(emotionEntry);
                while(cursor.moveToNext()) {
                    emotionEntry = new EmotionEntry(cursor.getLong(0),cursor.getString(1),cursor.getLong(2));
                    emotionsArrayList.add(emotionEntry);
                }
                return emotionsArrayList;
            }else {
                return emotionsArrayList;
            }
        }finally {
            cursor.close();
        }
    }

}
