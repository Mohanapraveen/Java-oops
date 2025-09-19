package Oops.Super_keyword;

public class Main {
    public static void main(String[] args){
        BoxWeight obj=new BoxWeight();
        BoxWeight obj1=new BoxWeight(2,4,6,10);
        Box obj2=new BoxWeight(5,3,4,6);
        Box obj3=new Box(obj2);

//        System.out.println(obj1.l);
//        System.out.println(obj.l);
//        System.out.println(obj2.l);
//        System.out.println(obj3.l);
        System.out.println(obj3);
//        System.out.println(obj2.weight);// cannot be accessed as box doesn't have any idea about
//        child/subclass variables
    }
}
