package java8;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class CollectorsSet
{
    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(10, 80, 30, 90, 10, 30, 60);

        Set<Integer> result = list.stream().collect(Collectors.toSet());
        System.out.println(result);
    }
}
