package com.example.periodtrackerforbubs;

import android.app.Activity;
import android.os.Bundle;
import android.widget.LinearLayout;

public class MainActivity extends Activity {

    LinearLayout calendarDates;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        CalendarViewBuilder calendarViewBuilder = new CalendarViewBuilder(this);
        CalendarCalculator calendarCalculator = new CalendarCalculator();
        //Creates calendarDates which is a Linear Layout
        calendarDates = findViewById(R.id.calendarDates);
        int year = 2026;
        int month = 12;
        calendarViewBuilder.createWeeks(calendarCalculator.getNumberOfWeeks(
                calendarCalculator.getDaysInTheMonth(year, month),
                calendarCalculator.getNumberOfEmptySpaces(year,month)),
                year,month, calendarDates);
    }
}