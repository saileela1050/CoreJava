package datetimeapi;

import java.time.LocalTime;

public class TimeExample {

    public static void main(String[] args) {

        LocalTime localTime=LocalTime.of(18,30,48);
        System.out.println(localTime.getHour());
        System.out.println(localTime.getMinute());
        System.out.println(localTime.getSecond());

    }
    }
