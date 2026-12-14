package com.example.periodtrackerforbubs;

import android.app.Activity;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    LinearLayout calendarDates;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        calendarDates = findViewById(R.id.calendarDates);
        TextView calendarDateTextView = new TextView(this);
        calendarDateTextView.setText("1");
        calendarDates.addView(calendarDateTextView);
    }
}