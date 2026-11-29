package java8;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CollectorsMap {

    public static void main(String[] args){

            List<String> list= Arrays.asList("jan","poi","gt");

            Map<Integer,String> result=list.stream().
                    collect(Collectors.toMap(String::length, name->
                    name,(oldValue,newValue)->oldValue));


            System.out.println(result);

    }
}
