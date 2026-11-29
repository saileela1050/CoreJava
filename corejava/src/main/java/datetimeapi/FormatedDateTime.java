package datetimeapi;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class FormatedDateTime {

    public static void main(String[] args){

        String dateString="25-12-2009";
        DateTimeFormatter dateTimeFormatter=DateTimeFormatter.ofPattern("dd-MM-yyyy");
        LocalDate date= LocalDate.parse(dateString,dateTimeFormatter);

        System.out.println(date);
    }
}
