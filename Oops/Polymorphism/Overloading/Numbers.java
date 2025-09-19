package Oops.Polymorphism.Overloading;

public class Numbers {

    public static int sum(int a,int b){
        return a+b;
    }
    public  double sum(double a ,double b){
        return a+b;
    }
    public static double sum(double a ,int b){
        return a+b;
    }
    public static double sum(int a ,double b){
        return a+b;
    }

}
