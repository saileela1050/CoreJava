package java8;

import java.util.Arrays;
import java.util.List;

public class StreamDistinct {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(10, 30, 20,20,10,65, 80, 67);
        numbers.stream().distinct().forEach(System.out::println);
    }
}
