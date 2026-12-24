package com.example.periodtrackerforbubs;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.view.GestureDetector;

import java.time.LocalDate;

public class CalendarViewBuilder {
    private Context context;
    private Drawable clickedDateOriginalBackground;
    private TextView clickedDateTextView;
    private PeriodDatabaseHelper periodDatabaseHelper;
    private CalendarCalculator calendarCalculator = new CalendarCalculator();

    public CalendarViewBuilder(Context context){
        this.context = context;
        this.periodDatabaseHelper = new PeriodDatabaseHelper(context);
    }


    private ClickedDate clickedDate;
    public void setClickedDate(ClickedDate clickedDate){
        this.clickedDate =  clickedDate;
    };
    public interface ClickedDate{
        void onDateClicked(LocalDate localDate);
        void onPeriodDayChanged();

    }

    public void addDatesToWeek(int year, int month, int startDate,int endDate, LinearLayout someWeek){
        LocalDate todaysDate = LocalDate.now();
        //Set Parameters//
        float height = TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP,
                36, context.getResources().getDisplayMetrics());
        int intHeight = (int) height;
        for (int i = startDate; i <= endDate; i++) {
            LocalDate checkDate = LocalDate.of(year, month, i);
            TextView calendarDateTextView = new TextView(context);
            GestureDetector gestureDetector = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() {
                @Override
                public boolean onSingleTapConfirmed(android.view.MotionEvent e ){
                    if(clickedDate != null){
                        if(clickedDateTextView != null){
                            clickedDateTextView.setBackground(clickedDateOriginalBackground);
                        }
                        clickedDateOriginalBackground = calendarDateTextView.getBackground();
                        clickedDateTextView = calendarDateTextView;
                        calendarDateTextView.setBackgroundResource(R.drawable.selected_date);
                        clickedDate.onDateClicked(checkDate);
                    }
                    return true;
                }

                @Override
                public boolean onDoubleTap(android.view.MotionEvent e) {
                    int currentFlowLevel = periodDatabaseHelper.getFlowLevel(checkDate);
                    if (currentFlowLevel == 3) {
                        periodDatabaseHelper.removePeriodDay(checkDate);
                    } else {
                        periodDatabaseHelper.addPeriodDay(checkDate, currentFlowLevel + 1);
                    }
                    calendarDateTextView.post(() ->{
                        if(clickedDate !=null){
                            clickedDate.onPeriodDayChanged();
                        }
                    });
                    return true;
                }
            });
            calendarDateTextView.setOnTouchListener((v, event)-> {
                gestureDetector.onTouchEvent(event);
                return true;
            });
            calendarDateTextView.setText(String.valueOf(i));
            //Flow level behaviors
            int flowlevel = periodDatabaseHelper.getFlowLevel(checkDate);
            if(flowlevel == 1){
                calendarDateTextView.setBackgroundResource(R.drawable.light_period_day);
            }
            else if(flowlevel == 2){
                calendarDateTextView.setBackgroundResource(R.drawable.medium_period_day);
            }
            else if(flowlevel == 3){
                calendarDateTextView.setBackgroundResource(R.drawable.heavy_period_day);
            }
            else if(todaysDate.equals(checkDate)){
                calendarDateTextView.setBackgroundResource(R.drawable.todays_date);
            }
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(0, intHeight, 1f);
            calendarDateTextView.setLayoutParams(params);
            calendarDateTextView.setTextColor(Color.WHITE);
            calendarDateTextView.setGravity(Gravity.CENTER);
            someWeek.addView(calendarDateTextView);
        }
    }
    public void addEmptySpacesToWeek(int numberOfEmptySpaces, LinearLayout someWeek) {
        //Set Parameters//
        float height = TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP,
                36, context.getResources().getDisplayMetrics());
        int intHeight = (int) height;
        for(int i = 0;  i < numberOfEmptySpaces; i++){
            TextView calendarDateTextView = new TextView(context);
            calendarDateTextView.setText(" ");
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(0, intHeight, 1f);
            calendarDateTextView.setLayoutParams(params);
            calendarDateTextView.setTextColor(Color.WHITE);
            calendarDateTextView.setGravity(Gravity.CENTER);
            someWeek.addView(calendarDateTextView);
        }
    }



    public void initializeNewWeek(LinearLayout newWeek){
        newWeek.setOrientation(LinearLayout.HORIZONTAL);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        newWeek.setLayoutParams(params);
    }

    public void createWeeks(int numberOfWeeks, int year, int month, LinearLayout calendarDates){
        calendarDates.removeAllViews();
        for(int i = 0; i < numberOfWeeks; i++){
            LinearLayout newWeek = new LinearLayout(context);
            initializeNewWeek(newWeek);
            int startDate = i * 7 + 1;
            int endDate = startDate +6;
            if(i == 0){
                addEmptySpacesToWeek(calendarCalculator.getNumberOfEmptySpaces(year, month),newWeek);
                endDate = startDate +6 - calendarCalculator.getNumberOfEmptySpaces(year, month);
                addDatesToWeek(year, month, startDate, Math.min(calendarCalculator.getDaysInTheMonth(year,month), endDate ), newWeek);
            }else {
                addDatesToWeek(year, month, startDate - calendarCalculator.getNumberOfEmptySpaces(year, month), Math.min(calendarCalculator.getDaysInTheMonth(year, month), endDate - calendarCalculator.getNumberOfEmptySpaces(year, month)), newWeek);
            }
            if(i == numberOfWeeks - 1 ){
                if(newWeek.getChildCount() % 7 != 0){
                    addEmptySpacesToWeek(7- newWeek.getChildCount(), newWeek);
                }
            }calendarDates.addView(newWeek);
        }
    }
}
