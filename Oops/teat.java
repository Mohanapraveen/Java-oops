package Oops;

public class teat {
    static int y=11;
    int x=10;
    public static void main(String[] args) {
        teat num=new teat();
        System.out.println(num.toString());
        teat obj=new teat();
        obj.x=11;
        y=13;
        System.out.println(obj.x);
        System.out.println(y);
//         obj1=new teat()
        num.met();
//        num.finalize();
    }
    public void met(){
        System.out.println(x);
    }
}
