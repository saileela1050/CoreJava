package datetimeapi;

import java.time.LocalDate;

public class CheckLeapYear {
    public static void main(String[] args){

        LocalDate localDate=LocalDate.of(2024,8,21);
        System.out.println(localDate.isLeapYear());
    }
}
