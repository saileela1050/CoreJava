package java8;

import java.util.function.Consumer;

public class ConsumerEx {

    public static void main(String[] args){

        Consumer<String> first= name->
                System.out.println("name:"+name);

        Consumer<String> second=name->
                System.out.println("welcome:"+name);

        first.andThen(second).accept("Ramkih");
    }
}
