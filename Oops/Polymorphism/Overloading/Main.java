package Oops.Polymorphism.Overloading;
import java.util.*;
public class Main {
    public static void main(String[] args){
        Numbers num=new Numbers();
        System.out.println(Numbers.sum(5,6));
        System.out.println(num.sum(4.5,5.6)); // sum method is non static so no warning
        System.out.println(num.sum(10,5.6));
//         In Java, static methods should be accessed using the class name, not through an object.
//System.out.println(num.sum(10, 5.6));
//...works but gives a warning, because you're accessing a static method in a non-static way (through an object).
//
//❗ Warning Message (typically):
//“Static method should be accessed in a static way”

    }
}
//public class Numbers {
//
//    public static int sum(int a,int b){
//        return a+b;
//    }
//    public static int sum(double a ,double b){
//        return a+b;
//    }
//
//}
