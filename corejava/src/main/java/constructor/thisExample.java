package constructor;

class Empk{

    Empk(){
        this("name");
        System.out.println("default const");
    }

    Empk(String name){
        System.out.println("Name:"+name);
    }
}
public class thisExample {

    public static void main(String[] args){

    Empk empk=new Empk();

    }
}
