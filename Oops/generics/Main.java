package Oops.generics;
import java.util.*;

public class Main {
    public static void main(String[] args){
        ArrayList list=new ArrayList();
        list.add(10);
        list.add("Number");
        list.add(true);
        list.add('Y');
        String str=new String(list.toString());
        String str1=list.toString();
        System.out.println(str);
        System.out.println(str1);
        System.out.println(list.toString());
        System.out.println(list);
    }
}
