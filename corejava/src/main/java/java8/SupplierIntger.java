package java8;

import java.util.function.Supplier;

public class SupplierIntger {
    public static void main(String[] args){

        Supplier<Integer> number=()->20;
        System.out.println(number.get());
    }
}
