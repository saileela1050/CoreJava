package java8;


import java.util.function.Consumer;

public class NonStaticConsumerMethodrefe {

    void display(String name){
        System.out.println("hello:"+name);
    }
    public static void main(String[] args){

        NonStaticConsumerMethodrefe nonstatic=new NonStaticConsumerMethodrefe();
        Consumer<String> consumer=nonstatic::display;
        consumer.accept("ljh");

    }
}
