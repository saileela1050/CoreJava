package datetimeapi;

import java.time.LocalDate;

public class DateCompares {

    public static void main(String[] args){

        LocalDate localDate=LocalDate.of(2026,9,20);
        LocalDate localDate1=LocalDate.of(2027,9,20);
        System.out.println(localDate.isAfter(localDate1));
        System.out.println(localDate.isBefore(localDate1));

        System.out.println(localDate.isEqual(localDate1));


    }
}
