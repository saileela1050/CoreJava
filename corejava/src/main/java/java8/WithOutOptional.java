package java8;

import java.util.Arrays;
import java.util.List;

public class WithOutOptional {

    public static void main(String[] args) {

        String name = null;

        if (name != null) {
            System.out.println(name.length());
        } else {
            System.out.println("name is null");
        }
    }
}
