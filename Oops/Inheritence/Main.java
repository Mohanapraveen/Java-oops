package Oops.Inheritence;

public  class Main {


    public static void main(String[] args){
//        Main obj=new Main();

        A obj=new A();
        B obj1=new B();

        A obj2=new B();
        obj1.howl();
//        obj2.m1();
////        obj2.bark();
//        A.bark();
////        obj2.howl();

        A obj3=new B();
        obj3.bark();
    }
}
