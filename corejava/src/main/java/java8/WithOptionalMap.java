package java8;

import java.util.Optional;

public class WithOptionalMap {

    public static void main(String[] args) {

        Optional<String> optional = Optional.of("Ragt");
        Optional<String> result = optional.map(String::toUpperCase);
        System.out.println(result.get());
    }
}
