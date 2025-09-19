package Oops.generics.Comparator;

import java.util.Comparator;

public class Student implements Comparable<Student> {
    String name;
    int mark;
    Student (int mark,String name){
        this.mark=mark;
        this.name=name;
    }
    public String toString(){
        return mark + " ";
    }
    public int  compareTo(Student o) {
        System.out.println("In compare to");
        int diff=(int) (this.mark-o.mark);
        return diff;
    }
//    Compares its two arguments for order. Returns a negative integer, zero,
//    or a positive integer as the first argument is less than, equal to, or greater than the second.
}
