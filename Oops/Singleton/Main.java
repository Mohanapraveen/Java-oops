package Oops.Singleton;

public class Main {
    public static void main(String[] args){
        Singleton obj= Singleton.getInstance();
        Singleton obj1= Singleton.getInstance();
        Singleton obj2= Singleton.getInstance();
        System.out.println(obj);
        System.out.println(obj1);
        System.out.println(obj2);
        System.out.println(obj == obj1);
    }
}
//output: All points to same instance
//Oops.Singleton.Singleton@5f184fc6
//Oops.Singleton.Singleton@5f184fc6
//Oops.Singleton.Singleton@5f184fc6
//true