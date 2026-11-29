package java8;

import java.util.Arrays;
import java.util.List;

public class StreamCount {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(10, 30, 20, 80, 67);
        long count=numbers.stream().filter(n->n>20).count();

        System.out.println(count);
    }
}
