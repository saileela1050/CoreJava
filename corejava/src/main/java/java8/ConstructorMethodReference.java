package java8;

import java.util.function.Supplier;

class Employee{
    Employee(){
        System.out.println("Employee obkevt created");
    }
}
public class ConstructorMethodReference {

    public static void main(String[] args){

        Supplier<Employees>obj= Employees::new;
        obj.get();

    }
}
