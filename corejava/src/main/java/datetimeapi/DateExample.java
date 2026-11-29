package datetimeapi;

import java.time.LocalDate;

public class DateExample {

    public static void main(String[] args){

        LocalDate localDate=LocalDate.of(2025,9,6);
        System.out.println("year:"+localDate.getYear());
        System.out.println("moth:"+localDate.getMonth());
        System.out.println("dayofmonth:"+localDate.getDayOfWeek());
    }
}
