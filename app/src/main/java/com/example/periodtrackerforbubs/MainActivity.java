package com.example.periodtrackerforbubs;

import android.app.Activity;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.LinearLayout.LayoutParams;
import android.graphics.Color;
import android.view.Gravity;
import android.util.TypedValue;

public class MainActivity extends Activity {
    LinearLayout calendarDates;
    LinearLayout firstWeek;
    LinearLayout.LayoutParams params;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        //Creates calendarDates which is a Linear Layout
        calendarDates = findViewById(R.id.calendarDates);
        //firstWeek Layout
        firstWeek = new LinearLayout(this);
        firstWeek.setOrientation(LinearLayout.HORIZONTAL);
        params = new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        firstWeek.setLayoutParams(params);
        //Creates calendarDateTextView which is a TextView
        for (int i = 1; i <= 7; i++) {
            TextView calendarDateTextView = new TextView(this);
            calendarDateTextView.setText(String.valueOf(i));
            //Set Parameters//
            float height = TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP,
                    36, getResources().getDisplayMetrics());
            int intHeight = (int) height;
            params = new LayoutParams(0, intHeight, 1f);
            calendarDateTextView.setLayoutParams(params);
            calendarDateTextView.setTextColor(Color.WHITE);
            calendarDateTextView.setGravity(Gravity.CENTER);
            firstWeek.addView(calendarDateTextView);
        }
        calendarDates.addView(firstWeek);
    }
}