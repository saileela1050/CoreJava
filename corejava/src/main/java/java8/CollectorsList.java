package java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CollectorsList {

    public static void main(String[] args){

        List<Integer> list= Arrays.asList(10,80,30,90,10,30,60);
        List<Integer> result=
                list.stream()
                        .filter(n->n>20)
                        .collect(Collectors.toList());

        System.out.println(result);
    }
}
