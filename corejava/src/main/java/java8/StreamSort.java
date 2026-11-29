package java8;

import java.util.Arrays;
import java.util.List;

public class StreamSort {

    public static void main(String[] args) {

        List<Integer> numbers= Arrays.asList(10,30,20,80,67);
        numbers.stream().sorted().forEach(System.out::println);
    }
    }
