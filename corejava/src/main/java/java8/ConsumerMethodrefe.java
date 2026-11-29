package java8;

import java.util.function.Consumer;

public class ConsumerMethodrefe {

    static void display(String name){

        System.out.println(name);
    }
    public static void main(String[] args){

        Consumer<String> obj=ConsumerMethodrefe::display;
        obj.accept("uyt");

    }
}
