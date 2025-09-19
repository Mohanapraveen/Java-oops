package Oops.Zproblem.rough;

public class p1 {
    String name="I love you";
    public static void m1(){
        System.out.println("p1");
    }
}
class A extends p1{
    String name="Not interested";
    public static void m1(){
        System.out.println("A");
    }
}
class Main{
    public static void main(String[] args){
        p1 s=new p1();
        A s1=new A();
        p1 s2=new A();
        System.out.println(s.name);
        System.out.println(s1.name);
        System.out.println(s2.name);

        s.m1();
        s1.m1();
        s2.m1();
    }
}
// in conclusion variable cannot be overridden so it depends on reference type