package java8;


import java.util.Optional;

public class WithOptional {

    public static void main(String[] args) {

        Optional<String>name= Optional.ofNullable(null);
        System.out.println(name.isPresent());
    }
}
