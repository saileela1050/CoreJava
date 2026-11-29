package datetimeapi;

import java.time.LocalDate;

public class FirstAndLastday {

    public static void main(String[] args){

        LocalDate localDate=LocalDate.of(2025,12,13);
        System.out.println(localDate.withDayOfMonth(1));
        System.out.println(localDate.withDayOfMonth(localDate.lengthOfMonth()));

    }
}
