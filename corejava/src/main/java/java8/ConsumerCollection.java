package java8;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class ConsumerCollection {

    public static void main(String[] args){

        List<String> names= Arrays.asList("hen","kin","jins");
        Consumer<String> consumer=name->
                System.out.println(name);

        names.forEach(consumer);
    }
}
