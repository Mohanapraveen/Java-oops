package Oops.Encapsulation;

public class Student {
    private String name;
    private int age;

//    public Student(String name, int age) {
//        this.name=name;
//        this.age=age;
//    }

    public Student() {

    }

    public void setName(String name){
        this.name=name;
    }
    public String getName(){
        return name;
    }
    public void setAge(int age){
        if(age > 0){
            this.age=age;
        }
        else{
            System.out.println("Invalid Age");
        }
    }
    public int getAge(){
        return age;
    }
}
class Main{
    public static void main(String[] args){
        Student s=new Student();
//        Student s1=new Student("John",20);
        s.setName("John");
        s.setAge(20);
        System.out.println(s.getName());
        System.out.println(s.getAge());
    }
}
