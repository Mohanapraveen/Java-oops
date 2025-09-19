package Oops.Abstraction;

public class Son extends Parent {
//    int age;
    public Son(int age){
        super(age);
    }
    public void career(String str){
        System.out.println("I am a "+ str);
    }
    public void partner(String type,int age){
        System.out.println("She should have " + type + " hair and below" + age);
    }

}
