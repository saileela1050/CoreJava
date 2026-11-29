package java8;

import java.util.function.Consumer;

public class ConsumerExample {

    public static void main(String[] args){

        Consumer<String> display= name->
                System.out.println(name);
        display.accept("sai");
        display.accept("leela");

    }
}
