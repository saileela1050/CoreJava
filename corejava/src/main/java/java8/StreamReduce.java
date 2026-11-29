package java8;

import java.util.Arrays;
import java.util.List;

public class StreamReduce {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(10, 30, 20, 80, 67);

       long reduce= numbers.stream().reduce(0, (a, b) -> a + b);
        System.out.println(reduce);
    }
}
