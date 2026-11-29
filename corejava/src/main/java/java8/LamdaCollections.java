package java8;


import java.util.Arrays;
import java.util.List;

public class LamdaCollections {

    public static void main(String[] args){

        List<String> names= Arrays.asList("Rahul","Ravi","sai","jau");
        names.forEach(name->System.out.println(name));
    }
}
