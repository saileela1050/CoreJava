package datetimeapi;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Main {

    public static void main(String[] args){

        LocalDate localDate=LocalDate.of(2026,8,30);
        LocalDateTime localDate1=LocalDateTime.of(2026,8,30,2,20,18);

        DateTimeFormatter dateTimeFormatter=DateTimeFormatter.ofPattern("dd-MM-yyyy");
        System.out.println(localDate.format(dateTimeFormatter));

        DateTimeFormatter dateTimeFormatter1=DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        System.out.println(localDate1.format(dateTimeFormatter1));
    }
}
