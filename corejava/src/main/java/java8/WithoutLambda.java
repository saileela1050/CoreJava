package java8;

interface MyInterface{
    void display();
}

public class WithoutLambda {

    public static void main(String[] args){
      MyInterface myInterface=new MyInterface() {
          public void display() {
            System.out.println("Without Lambda");
          }
      };

myInterface.display();
    }
}
