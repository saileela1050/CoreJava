package datetimeapi;

import java.time.LocalDateTime;

public class DateTimeExample
{

    public static void main(String[] args) {

        LocalDateTime localDateTime=LocalDateTime.now();
        System.out.println(localDateTime);

        LocalDateTime localDateTime1=LocalDateTime.of(2006,8,30,4,30,43);

        System.out.println(localDateTime1);

        System.out.println(localDateTime1.getYear());
        System.out.println(localDateTime1.getMonth());

        System.out.println(localDateTime1.getDayOfMonth());
        System.out.println(localDateTime1.getMinute());
        System.out.println(localDateTime1.getSecond());
        System.out.println(localDateTime1.getHour());

    }
    }
