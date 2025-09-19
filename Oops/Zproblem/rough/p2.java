package Oops.Zproblem.rough;

public class p2 {
    public static void main(String[] args) {
        p2 ob=new p2();
//        ob.sum(10,20,30,40);
//        ob.sum(new int[]{10,20,30,40});
//        ob.sum();

        int[] a={10,20,30,40,50};
        int[] b={1,2,3,4,5};
        ob.sum(a,b);
        ob.sum(new int[][] {{10,20,30,40,50},{1,2,3,4,5}});
    }
    public void sum(int ... a){
        int total=0;
        for(int i=0;i<a.length;i++){
            total+=a[i];
        }
        System.out.println(total);
    }
    public void sum(int[] ... a){
        int total=0;
        for(int[]x : a){
            for(int x1:x){
                total+=x1;
            }
        }
        System.out.println(total);
    }


}
