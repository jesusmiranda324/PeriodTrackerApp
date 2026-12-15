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

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.LocalTime;

public class MainActivity extends Activity {
    LinearLayout calendarDates;
    LinearLayout.LayoutParams params;
    //methods//
    //method to add dates to week
    public void addDatesToWeek(int year, int month, int startDate,int endDate, LinearLayout someWeek){
        LocalDate todaysDate = LocalDate.now();
        //Set Parameters//
        float height = TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP,
                36, getResources().getDisplayMetrics());
        int intHeight = (int) height;
        for (int i = startDate; i <= endDate; i++) {
            LocalDate checkDate = LocalDate.of(year, month, i);
            TextView calendarDateTextView = new TextView(this);
            calendarDateTextView.setText(String.valueOf(i));
            if(todaysDate.equals(checkDate)){
                calendarDateTextView.setBackgroundResource(R.drawable.todays_date);
            }
            params = new LayoutParams(0, intHeight, 1f);
            calendarDateTextView.setLayoutParams(params);
            calendarDateTextView.setTextColor(Color.WHITE);
            calendarDateTextView.setGravity(Gravity.CENTER);
            someWeek.addView(calendarDateTextView);
        }
    }
    public void addEmptySpacesToWeek(int numberOfEmptySpaces, LinearLayout someWeek) {
        //Set Parameters//
        float height = TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP,
        36, getResources().getDisplayMetrics());
        int intHeight = (int) height;
        for(int i = 0;  i < numberOfEmptySpaces; i++){
            TextView calendarDateTextView = new TextView(this);
            calendarDateTextView.setText(" ");
            params = new LayoutParams(0, intHeight, 1f);
            calendarDateTextView.setLayoutParams(params);
            calendarDateTextView.setTextColor(Color.WHITE);
            calendarDateTextView.setGravity(Gravity.CENTER);
            someWeek.addView(calendarDateTextView);
        }
    }

    public int getDaysInTheMonth(int year, int month){
        YearMonth monthRequested = YearMonth.of(year, month);
        int daysInMonth = monthRequested.lengthOfMonth();
        return daysInMonth ;
    }
    public int getNumberOfEmptySpaces(int year, int month){
        DayOfWeek today= LocalDate.of(year,month, 1).getDayOfWeek();
        return today.getValue() % 7 ;
    }

    public int getNumberOfWeeks(int daysInTheMonth, int nubmerOfEmptySpaces){
        int acutalDaysInTheMonth = daysInTheMonth + nubmerOfEmptySpaces;
        if(acutalDaysInTheMonth % 7 == 0){
            return acutalDaysInTheMonth / 7;
        }else{
            return (acutalDaysInTheMonth / 7) +1;
        }
    }

    public void initializeNewWeek(LinearLayout newWeek){
        newWeek.setOrientation(LinearLayout.HORIZONTAL);
        params = new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        newWeek.setLayoutParams(params);
    }

    public void createWeeks(int numberOfWeeks, int year, int month){
        calendarDates.removeAllViews();
        for(int i = 0; i < numberOfWeeks; i++){
            LinearLayout newWeek = new LinearLayout(this);
            initializeNewWeek(newWeek);
            int startDate = i * 7 + 1;
            int endDate = startDate +6;
            if(i == 0){
                addEmptySpacesToWeek(getNumberOfEmptySpaces(year, month),newWeek);
                endDate = startDate +6 - getNumberOfEmptySpaces(year, month);
                addDatesToWeek(year, month, startDate, Math.min(getDaysInTheMonth(year,month), endDate ), newWeek);
            }else {
                addDatesToWeek(year, month, startDate - getNumberOfEmptySpaces(year, month), Math.min(getDaysInTheMonth(year, month), endDate - getNumberOfEmptySpaces(year, month)), newWeek);
            }
            if(i == numberOfWeeks - 1 ){
               if(newWeek.getChildCount() % 7 != 0){
                   addEmptySpacesToWeek(7- newWeek.getChildCount(), newWeek);
               }
            }calendarDates.addView(newWeek);
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        //Creates calendarDates which is a Linear Layout
        calendarDates = findViewById(R.id.calendarDates);
        int year = 2026;
        int month = 12;
        createWeeks(getNumberOfWeeks(getDaysInTheMonth(year, month), getNumberOfEmptySpaces(year,month)), year,month);
    }
}