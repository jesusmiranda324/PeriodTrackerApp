package com.example.periodtrackerforbubs;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.YearMonth;

public class CalendarCalculator {
    static public int getDaysInTheMonth(int year, int month){
        YearMonth monthRequested = YearMonth.of(year, month);
        int daysInMonth = monthRequested.lengthOfMonth();
        return daysInMonth ;
    }
    static public int getNumberOfEmptySpaces(int year, int month){
        DayOfWeek today= LocalDate.of(year,month, 1).getDayOfWeek();
        return today.getValue() % 7 ;
    }

    static public int getNumberOfWeeks(int daysInTheMonth, int nubmerOfEmptySpaces){
        int acutalDaysInTheMonth = daysInTheMonth + nubmerOfEmptySpaces;
        if(acutalDaysInTheMonth % 7 == 0){
            return acutalDaysInTheMonth / 7;
        }else{
            return (acutalDaysInTheMonth / 7) +1;
        }
    }
}
