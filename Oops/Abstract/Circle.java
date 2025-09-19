package Oops.Abstract;

public class Circle extends Shapes{
    double rad=15;
    public Circle(double rad){
        this.rad=rad;
    }
    double area(){
        return Math.PI *rad*rad;
    }
    public void CircleCol(){
        System.out.println("Circle Colour:Yellow");
    }
}
