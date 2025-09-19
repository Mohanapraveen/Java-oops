package Oops.Super_keyword;

public class BoxWeight extends Box {
    double weight;
    public BoxWeight(){
//        super(l,w,h);
        weight=10;
    }
    public BoxWeight(double l,double w,double h,double weight){
        super(l,w,h);
        this.weight=weight;
    }
}
