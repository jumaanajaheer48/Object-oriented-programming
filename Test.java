 class Animal {
    String colour = "black";
    
}
class Cat extends Animal{
    String colour = "White";
    void printcolour(){
        System.out.println(colour);
        System.out.println(super.colour);
    }
}
public class Test {
    public static void main(String[] args){
        Cat c = new Cat();
        c.printcolour();
    }
}
