package java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CollectorsCounting {

    public static void main(String[] args){

        List<Integer> numbers= Arrays.asList(10,48,76,28);
        long count=numbers.stream().filter(n->n>20)
                .collect(Collectors.counting());

        System.out.println(count);
    }
}
