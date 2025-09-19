package Oops.Polymorphism.Overriding;

public class Main {
    public static void main(String[] args) {

        Shape n1=new Shape();
        Circle n2=new Circle();

        Shape n3=new Circle();
        Shape n4=new Triangle();

        n1.area();//This is shape
        n2.area();//This is Circle
        n3.area();//This is Circle
        n4.area();//This is triangle

        //Special case here the resolution is taken care by java Virtual memory So it depends on Child object
        // and parent is used as reference class to access the common methods in both

        n2.area1();//This is Circle1
//        n3.area1();//No candidates found for method call n3.area1().
//        we cannot access the specific methods which is present in child class only with parent reference
        n2.perimeter();
        System.out.println(n2);
    }
}
