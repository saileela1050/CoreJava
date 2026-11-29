package java8;

import java.util.Arrays;
import java.util.List;

public class StreamUsingFilter {

    public static void main(String[] args) {

     List<Integer> list= Arrays.asList(1,20,90,50,26);


         list.
             stream().
             filter(n->n%2==0).
             forEach(System.out::println);
    }
    }
