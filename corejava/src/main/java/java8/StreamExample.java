package java8;

import java.util.Arrays;
import java.util.List;

public class StreamExample {

    public static void main(String[] args){

        List<Integer> list= Arrays.asList(30,89,18,100);
        list.stream()
                .filter(lists->lists>10)
                .forEach(System.out::println);
    }
}
