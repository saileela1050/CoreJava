package java8;

import java.util.Optional;

public class WithOptionalOrElse {

    public static void main(String[] args){

        Optional<String> optional=Optional.empty();
        String result=optional.orElse("unnow");
        System.out.println(result);
    }
}
