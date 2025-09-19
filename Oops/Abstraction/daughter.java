package Oops.Abstraction;

public class daughter extends Parent {
//    int age;
    public daughter(int age){
        super(age);
    }
    public void career(String str){
        System.out.println("I am a "+ str);
    }
    public void partner(String type,int age){
        System.out.println("He should look" + type + " and below " + age);
    }
}
