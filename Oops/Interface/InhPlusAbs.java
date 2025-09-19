package Oops.Interface;

public class InhPlusAbs {
    public static void main(String[] args) {
        Flyable ob=new Sparrow();
        ob.fly();
        Bird ob1=new Sparrow();
        ob1.MakeSound();
    }
}

interface Flyable{
    void fly();
}
abstract class Bird{
    abstract void MakeSound();
}
class Sparrow extends Bird implements Flyable{
    public void fly(){
        System.out.println("Sparrow is flying");
    }
    public void MakeSound(){
        System.out.println("Chirp Chirp");
}
//class Sparrow implements Flyable extends Bird{
//
//    }
}