package Oops.AdditionalInfo;

public class Var_Arg {
    public static void main(String[] args){
        m1(10,20,30);
        m1(new int[]{10,20,30,40,50});

        int[] a={10,20,30};
        int[] b={50,60,70};
        m2(a,b);
        m2(new int[][]{{1,2,3,4},{5,6,7}});
    }
    public static void m1(int ... a){
        for(int num : a){
            System.out.print(num + " ");
        }
        System.out.println();
    }
    public static void m2(int[]...a){
        for(int []x:a){
            for(int x1:x){
                System.out.print(x1 + " ");
            }
            System.out.println();
        }
    }

}
