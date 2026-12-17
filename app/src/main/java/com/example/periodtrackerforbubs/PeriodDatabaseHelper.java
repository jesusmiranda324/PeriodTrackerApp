package com.example.periodtrackerforbubs;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.content.ContentValues;
import android.database.Cursor;

import java.time.LocalDate;

public class PeriodDatabaseHelper extends SQLiteOpenHelper {
    public PeriodDatabaseHelper(Context context){
        super(context, "period_tracker.db",null,1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL( "CREATE TABLE period_days(" +
            "date TEXT PRIMARY KEY" +
            ")");
    }
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
    }

    //Methods//
    public void addPeriodDay(LocalDate date){
        String dateStringFormat = date.toString();
        ContentValues contentValues = new ContentValues();
        contentValues.put("date",dateStringFormat);
        SQLiteDatabase db = getWritableDatabase();
        db.insert("period_days", null, contentValues);
    }
    public void removePeriodDay(LocalDate date){
        String dateStringFormat = date.toString();
        SQLiteDatabase db = getWritableDatabase();
        db.delete("period_days", "date = ?", new String[]{dateStringFormat});
    }
    public boolean isPeriodDay(LocalDate date){
        SQLiteDatabase db = getReadableDatabase();
        String dateStringFormat = date.toString();
        Cursor cursor = db.query("period_days",new String[]{"date"}, "date = ?",
                new String[]{dateStringFormat},null,null,null);
        try{
            return cursor.moveToFirst();
        }finally {
            cursor.close();
        }
    }

}
