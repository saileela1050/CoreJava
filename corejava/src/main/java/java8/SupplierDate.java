package java8;

import java.time.LocalDate;
import java.util.function.Supplier;

public class SupplierDate {

    public static void main(String[] args){

        Supplier<LocalDate> today=()->LocalDate.now();
        System.out.println(today.get());
    }
}
