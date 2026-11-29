package java8;

interface Calculator{
    int calculate(int a,int b);
}

public class LambdaMultipleStatements {

    public static void main(String[] args){

        Calculator obj=(a,b)->{
            int result=a+b;
            return result;
        };
      System.out.println(obj.calculate(10,90));
    }
}
