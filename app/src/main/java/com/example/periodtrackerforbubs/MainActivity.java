package com.example.periodtrackerforbubs;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class MainActivity extends Activity implements CalendarViewBuilder.ClickedDate   {

    LocalDate currentDate;
    LocalDate selectedDate;
    LinearLayout calendarDates;
    Button previousMonth;
    Button nextMonth;
    Button markPeriodDay;
    TextView selectedDateText;

    @Override
   public void onDateClicked(LocalDate localDate){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMMM d, yyyy");
        String selectedDateString = localDate.format(formatter);
        selectedDateText.setText(selectedDateString);
        selectedDate = localDate;
    }
    @Override
    public void onPeriodDayChanged(){
        updateCalendar();
    }
    public void updateCalendar(){
        int year = currentDate.getYear();
        int month = currentDate.getMonthValue();
        //creats Calendar Componets(e.g. days and weeks)
        CalendarViewBuilder calendarViewBuilder = new CalendarViewBuilder(this);
        calendarViewBuilder.setClickedDate(new CalendarViewBuilder.ClickedDate() {
            @Override
            public void onDateClicked(LocalDate localDate) {
                MainActivity.this.onDateClicked(localDate);
            }

            @Override
            public void onPeriodDayChanged() {
                MainActivity.this.onPeriodDayChanged();
            }
        });
        CalendarCalculator calendarCalculator = new CalendarCalculator();
        //Creates calendarDates which is a Linear Layout
        calendarViewBuilder.createWeeks(calendarCalculator.getNumberOfWeeks(
                        calendarCalculator.getDaysInTheMonth(year, month),
                        calendarCalculator.getNumberOfEmptySpaces(year,month)),
                year,month, calendarDates);

    }
    //creates month year title card
    public void updateMonthTitle(){
        TextView monthTitle = findViewById(R.id.monthTitle);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMMM yyyy");
        monthTitle.setText(currentDate.format(formatter));
    }
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        //comes with Android
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        //initializes current date/selected Date Text
        selectedDateText = findViewById(R.id.selectedDateText);
        currentDate = LocalDate.now();
        //Sets format for the title card
        updateMonthTitle();
        //Creates calendarDates which is a Linear Layout
        calendarDates = findViewById(R.id.calendarDates);
        //Creates buttons
        previousMonth = findViewById(R.id.previousMonth);
        previousMonth.setOnClickListener(v ->{
            currentDate = currentDate.minusMonths(1);
            updateCalendar();
            updateMonthTitle();
        });
        nextMonth = findViewById(R.id.nextMonth);
        nextMonth.setOnClickListener(v ->{
            currentDate = currentDate.plusMonths(1);
            updateCalendar();
            updateMonthTitle();
        });
        //Sets up database
        PeriodDatabaseHelper periodDatabaseHelper  = new PeriodDatabaseHelper(this);
        markPeriodDay = findViewById(R.id.markPeriodDay);
        markPeriodDay.setOnClickListener(v ->{
            if(selectedDate != null) {
                int currentFlowLevel = periodDatabaseHelper.getFlowLevel(selectedDate);
                if (currentFlowLevel == 3) {
                    periodDatabaseHelper.removePeriodDay(selectedDate);
                } else {
                    periodDatabaseHelper.addPeriodDay(selectedDate, currentFlowLevel + 1);
                }
                updateCalendar();
            }
            });

        updateCalendar();
    }
}