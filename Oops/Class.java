package Oops;
import java.util.*;
public class Class {
    public static void main(String[] args) {
        Student stud1 = new Student();
        Student stud2 = new Student(193,"Manoj",95);
        Student random=new Student(stud2);


//        stud1.roll=197;
//        stud2.roll=193;
//        stud1.name="Mohana";
//        stud1.mark=87.0f;
        System.out.println(stud1.roll);
        System.out.println(stud1.name);
        System.out.println(stud1.mark);

//        System.out.println(stud2.roll);
//        System.out.println(stud2.name);
//        System.out.println(stud2.mark);

//        System.out.println(random.roll);
//        System.out.println(random.name);
//        System.out.println(random.mark);
    }
}

class Student{
    int roll;
    String name;
    float mark;

//    public Student(){
//        this.roll=197;
//        this.name="Mohana";
//        mark=87;
//    }
        public Student(){
            //this will allow to you call below student constructor
            //internally Student(111,"Default Person",88)
            this(111,"Default Person",88);
        }
    public Student (int roll,String name,float mark){
        this.roll=roll;
        this.name=name;
        this.mark=mark;
    }
    public Student(Student other){
        this.roll=other.roll;
        this.name=other.name;
        this.mark=other.mark;
    }
}

