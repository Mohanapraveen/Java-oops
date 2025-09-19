package Oops;
import Oops.Encapsulation.Student;

public class Main {
//    public Student(String name,int age){
//        super(name,age)
//    }
    public static void main(String[] args){
        System.out.println("main1");
        Student s1=new Student();
        s1.setName("Mohan");
        s1.setAge(40);
        System.out.println(s1.getName());
        System.out.println(s1.getAge());
    }

}
