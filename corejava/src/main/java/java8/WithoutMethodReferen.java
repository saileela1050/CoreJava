package java8;

import java.util.Arrays;
import java.util.List;

public class WithoutMethodReferen {
    public static void main(String[] args){

        List<String> names= Arrays.asList("sai","poni","njune");
        names.forEach(name->System.out.println(name));
    }
}
