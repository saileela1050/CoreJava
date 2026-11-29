package java8;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class PedicateCollection {


public static void main(String[] args){

    List<Integer> salaries= Arrays.asList(100,300,8900);

    Predicate<Integer> check=salary->salary>3000;
    for(Integer salary:salaries){
        if(check.test(salary)){
            System.out.println(salary);
        }
    }
}
}
