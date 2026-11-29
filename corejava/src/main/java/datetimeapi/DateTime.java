package datetimeapi;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class DateTime {

public static void main(String[] args){

    LocalDate localDate=LocalDate.now();
    LocalTime localTime=LocalTime.now();
    LocalDateTime localDateTime=LocalDateTime.now();

    System.out.println("date:"+localDate);
    System.out.println("time:"+localTime);
    System.out.println("dateandtime:"+localDateTime);
}
}
