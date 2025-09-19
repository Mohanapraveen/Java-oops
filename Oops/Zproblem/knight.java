package Oops.Zproblem;


import java.util.*;
class knight {
    static int[] dx={2,1,-1,-2,-2,-1,1,2};
    static int[] dy={1,2,2,1,-1,-2,-2,-1};

    public static boolean isInSide(int x,int y,int N){
        return (x >=0 && x<N && y>=0 && y <N);
    }
    public static void main(String[] args) {
        // System.out.println("Try programiz.pro");
        Scanner obj=new Scanner(System.in);
        int n=8;
        int x=obj.nextInt();
        int y=obj.nextInt();
        List<String> positions =new ArrayList<>();
        int count=0;
        for(int i=0;i<n;i++){
            int newX=x+dx[i];
            int newY=y+dy[i];

            if(isInSide(newX,newY,n)){
                count++;
                positions.add("(" + newX + "," + newY + ")");
            }
        }
        System.out.println("Total Possible name:" + count);
        System.out.println("Point :"+ positions);

    }

}
