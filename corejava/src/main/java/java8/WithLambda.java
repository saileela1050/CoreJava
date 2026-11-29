package java8;

interface MyInterfaces{
    void display();
}
public class WithLambda {

    public static void main(String[] args){
        MyInterfaces myInterfaces=()-> {
            System.out.println("With lambda");
        };
        myInterfaces.display();
    }
}
