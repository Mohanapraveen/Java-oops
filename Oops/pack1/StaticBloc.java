package Oops.pack1;

public class StaticBloc {
    static int a=5;
//    a=10;//   Compilation error: "not a statement"
    static int b;
//    b=5;
    static {
        b=10;
    }

    static {
        System.out.println("Inside Static block");
        b=a*5;
    }
    public static void main(String[] args) {
        System.out.println(c);
        StaticBloc obj=new StaticBloc();
        System.out.println(StaticBloc.a +" "+ b);

        a+=5;
        System.out.println(a +" "+ b);
    }
    static int c=5;
}
//You can reassign a static variable:
//
//✅ At declaration
//
//✅ Inside static blocks
//
//✅ Inside methods
//
//❌ Not directly in the class body (outside blocks/methods)