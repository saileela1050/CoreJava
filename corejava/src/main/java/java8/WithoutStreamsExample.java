package java8;

import java.util.Arrays;
import java.util.List;

public class WithoutStreamsExample {

    public static void main(String[] args){

        List<Integer> list= Arrays.asList(1,2,8,9,10,20,70,43);
        for(Integer lists:list){
            if(lists>10){
                System.out.println(lists);
            }
        }
    }
}
