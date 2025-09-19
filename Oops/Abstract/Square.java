package Oops.Abstract;

public class Square extends Shapes{
    double sides;
    public Square(int sides,String color){
        super(color);
        this.sides=sides;
    }

    double area(){
        return sides*sides;
    }
    void SquareCol(){
        System.out.println("Square colour" + color);
    }
    void dispCol(){
        System.out.println("Square colour" + color);
    }
}
