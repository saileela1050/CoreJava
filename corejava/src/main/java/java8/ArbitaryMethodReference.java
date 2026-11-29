package java8;

import java.util.Arrays;
import java.util.List;

public class ArbitaryMethodReference {

    public static void main(String[] args){

        List<String> names= Arrays.asList("hye","hee","sgsrt");
        names.stream().map(String::toUpperCase).forEach(System.out::println);
    }
}
