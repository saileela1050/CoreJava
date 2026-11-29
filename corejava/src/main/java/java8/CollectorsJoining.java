package java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CollectorsJoining {

    public static void main(String[] args){

        List<String> names= Arrays.asList("Rahul","sagt","shhy");
        String result=names.stream().collect(Collectors.joining(","));
        System.out.println(result);
    }
}
