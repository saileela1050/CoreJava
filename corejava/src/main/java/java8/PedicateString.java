package java8;

import java.util.function.Predicate;

public class PedicateString {

    public static void main(String[] args){

        Predicate<String> predicate=name->name.startsWith("A");
        System.out.println(predicate.test("Sai"));
        System.out.println(predicate.test("Amit"));
    }
}
