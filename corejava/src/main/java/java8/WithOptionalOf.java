package java8;

import java.util.Optional;

public class WithOptionalOf {

    public static void main(String[] args){

        Optional<String> name=Optional.of("sai");

        System.out.println(name.get());
    }
}
