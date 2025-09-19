package Oops.generics.Comparator;

import java.util.Arrays;

public class Main {
    public static void main(String[] args){
        Student s1=new Student(94,"A");
        Student s2=new Student(97,"B");
        Student s3=new Student(91,"c");
        Student s4=new Student(98,"d");
        Student s5=new Student(99,"e");

//        System.out.println(s1.name);
        Student[] list={s1,s2,s3,s4,s5};
        System.out.println(Arrays.toString(list));
        Arrays.sort(list);
        System.out.println(Arrays.toString(list));
        //101-102 == -1
//        if(s1.compareTo(s2) ==0 ){
//            System.out.println("Both are equal");
//        }
//        else if(s1.compareTo(s2) > 0 ){
//            System.out.println("Student s1 mark is high");
//        }if(s1.compareTo(s2) < 0 ){
//            System.out.println("Student s2 mark is high");
//        }
    }
}
