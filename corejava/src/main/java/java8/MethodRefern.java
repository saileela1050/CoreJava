package java8;

import java.util.Arrays;
import java.util.List;

public class MethodRefern {

    public static void main(String[] args){

        List<String> names= Arrays.asList("kmd","gstt","gtte");
        names.forEach(System.out::println);
    }
}
