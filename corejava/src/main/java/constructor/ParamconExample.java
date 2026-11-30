package constructor;

class Grand{

    Grand(String name){
        System.out.println("Grand:"+name);
    }
}
class Parent extends Grand{

    Parent(){
        super("Liom");
        System.out.println("Parent const");
    }
}
class Childs extends Parent{

    Childs(){
        System.out.println("child constrcut");
    }
}
public class ParamconExample {

    public static void main(String[] args){

        Parent parent=new Parent();
    }
}
