package Oops.Interface;

class A{
    public interface Nested{
        boolean Oddfunc(int n);
    }
}
public class NestedInterface implements A.Nested{
    public boolean Oddfunc(int n){
//        return (n&1)==1?true:false;
        return (n & 1) == 1;
    }

}

class Main1{
    public static void main(String[] args){
        NestedInterface obj=new NestedInterface();
        A.Nested obj1=new NestedInterface();
        System.out.println(obj1.Oddfunc(5)); // whatever parent refernce
        // be the child class reference is taken into consideration
    }
}