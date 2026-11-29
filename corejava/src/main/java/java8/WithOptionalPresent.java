package java8;

import java.util.Optional;

public class WithOptionalPresent {

    public static void main(String[] args) {

        Optional<String> optional=Optional.ofNullable("Rahul");

        optional.ifPresent(value->System.out.println(value));

    }
    }
