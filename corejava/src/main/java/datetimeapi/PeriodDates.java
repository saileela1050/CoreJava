package datetimeapi;

import java.time.LocalDate;
import java.time.Period;

public class PeriodDates {

    public static void main(String[] args){

        LocalDate start=LocalDate.of(2026,9,30);
        LocalDate end=LocalDate.of(2023,3,18);

        Period period=Period.between(start,end);

        System.out.println(period.getYears());
        System.out.println(period.getMonths());
        System.out.println(period.getDays());
    }
}
