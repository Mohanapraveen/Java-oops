package Oops.Abstract;

public class Main {
    public static void main(String[] args){
//        Shapes ob=new Shapes();
        Square ob=new Square(10,"blue");
        Triangle ob1=new Triangle(10,5,"red");
        System.out.println(ob.area());
        System.out.println(ob1.area());

//        Shapes n=new Triangle()
        Circle n=new Circle(40);
        n.CircleCol();
        Shapes n1=new Circle(20);
//        n1.CircleCol();
        Shapes n2=new Triangle(10,5,"Black");
        n2.dispCol();
//        n2.TranCol();// see here we  can access child class methods with prent references
//        **********************************************************************************
        Triangle Up=new Triangle(11,2,"Blue"); // Upcasting
        Triangle down=(Triangle)Up; //DownCasting
        down.TranCol();
//        **********************************************************************************
    }
}
