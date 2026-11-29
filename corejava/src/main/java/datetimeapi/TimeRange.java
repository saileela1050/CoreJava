package datetimeapi;

import java.time.LocalTime;

public class TimeRange {

    public static void main(String[] args){

        LocalTime localTime=LocalTime.of(11,30);

        LocalTime startTime=LocalTime.of(6,30);
        LocalTime endTime=LocalTime.of(13,30);

        boolean result=!localTime.isBefore(startTime) && localTime.isBefore(endTime);
        System.out.println(result);

    }
}
