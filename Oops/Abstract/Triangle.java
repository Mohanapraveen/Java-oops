package Oops.Abstract;

public class Triangle extends Shapes{
    double base,height;
    Triangle(int base ,int height,String color){
        super(color);
        this.base=base;
        this.height=height;
    }
    double area(){
        return 0.5 * base * height;
    }
    public void TranCol(){
        System.out.println("Triangle colour:" + color);
    }
    public void dispCol(){
        System.out.println("Triangle colour:" + color);
    }
}
