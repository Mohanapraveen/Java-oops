package Oops.Super_keyword;

public class Box {
    double l;
    double w;
    double h;

    public Box(){
        l=1;
        w=2;
        h=3;
    }
    public Box(double l,double w,double h){
        this.l=l;
        this.w=w;
        this.h=h;

    }
    public Box(Box old){
        this.l=old.l;
        this.w=old.w;
        this.h=old.h;
    }

}
