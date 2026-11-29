package datetimeapi;

import java.time.Duration;
import java.time.LocalTime;

public class DurationTimes {

    public static void main(String[] args){

        LocalTime localTime=LocalTime.of(10,18);
        LocalTime localTime1=LocalTime.of(12,18);

        Duration duration=Duration.between(localTime,localTime1);
        System.out.println(duration.toHours());
        System.out.println(duration.toMinutes());
        System.out.println(duration.toSeconds());


    }
}
