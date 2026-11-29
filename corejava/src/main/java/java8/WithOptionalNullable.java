package java8;

import java.util.Optional;

public class WithOptionalNullable {


    public static void main(String[] args){
        String name=null;

        Optional<String> resulu=Optional.ofNullable(name);
        System.out.println(resulu.orElse("default name"));

    }
}
