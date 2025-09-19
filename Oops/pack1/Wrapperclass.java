package Oops.pack1;
import java.util.*;
public class Wrapperclass {
    public static void main(String[] args){
        Scanner obj=new Scanner(System.in);
        int a=obj.nextInt();
        System.out.println(a);
        Integer num=obj.nextInt();
        System.out.println(num.byteValue());
    }
}
