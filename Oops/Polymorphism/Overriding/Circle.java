package Oops.Polymorphism.Overriding;

public class Circle extends Shape{
    @Override
    void area(){

        System.out.println("This is Circle");
    }
    void area1(){
        System.out.println("This is Circle1");
    }
}
