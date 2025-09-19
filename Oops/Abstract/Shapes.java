package Oops.Abstract;

public abstract class Shapes {
    String color;
    public Shapes(){

    }

    public Shapes(String color){
        this.color=color;
    }
    abstract double area();

    void dispCol(){
        System.out.println("Shape Colour" + color);
    }
}
