package datetimeapi;

import java.time.LocalDate;

public class PlusAndMinus {

    public static void main(String[] args){

        LocalDate localDate=LocalDate.of(2026,9,30);
        System.out.println(localDate.plusYears(2));
        System.out.println(localDate.plusMonths(2));
        System.out.println(localDate.plusDays(2));
        System.out.println(localDate.minusYears(2));
        System.out.println(localDate.minusDays(2));


    }
}
