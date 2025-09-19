package Oops.Abstraction;

public abstract class Parent { //or abstract public class Parent
    int age;
    public Parent(int age){
        this.age=age;
    }
//    abstract Parent(){
//
//    } // we cannot create abstract constructors
    abstract void career(String name);
    abstract void partner(String type,int age);
}
