package com.example.periodtrackerforbubs;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.content.ContentValues;
import android.database.Cursor;

import java.time.LocalDate;

public class PeriodDatabaseHelper extends SQLiteOpenHelper {
    public PeriodDatabaseHelper(Context context){
        super(context, "period_tracker.db",null,3);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL( "CREATE TABLE period_days(" +
            "date TEXT PRIMARY KEY,"
                + "flow_level INTEGER" +
            ")");
    }
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS period_days");
        onCreate(db);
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

}
