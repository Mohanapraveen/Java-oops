package Oops.StaticFlow;

class Parent {
    static int x=10;
    static{
        m1();
        System.out.println("Pfsb");
    }

    public static void main(String[] args) {
        m1();
        System.out.println("Parent main");
    }
    public static void m1(){
        System.out.println(y);
    }
    static{
        System.out.println("Pssb");
    }
    static int y=20;
}
public class ParChildRel extends Parent{
    static int x=100;
    static {
        m1();
        System.out.println("Cfsb");
    }

    public static void main(String[] args) {
        m1();
        System.out.println("Child main");
    }
    public static void m1(){
        System.out.println(y);
//        System.out.println("Mathod hiding");
    }
    static{
        System.out.println("Cssb");
    }
    static int y=200;
}
//to get required output we need to run parChildRel file separately
