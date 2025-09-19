package Oops.Method_Signatures;

public class Test {
    public static void main(String[] args) {
        Test t=new Test();
        t.m1();
    }
    public void m1(){
        System.out.println("m1-1");

    }
    public void m1(int a){
        System.out.println("m1-a");
    }
    public int m1(int b,int c){
        System.out.println("m1-b");
        return b;
    }
    public void m1(float c){
        System.out.println("m1-c");
    }
}
