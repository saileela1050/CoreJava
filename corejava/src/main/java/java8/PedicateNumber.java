package java8;

import java.util.function.Predicate;

public class PedicateNumber {

    public static void main(String[] args){

        Predicate<Integer> predicate=number->number>=20;
        System.out.println(predicate.test(20));
        System.out.println(predicate.test(80));
    }
}
