package Oops.Zproblem;
import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int mon=obj.nextInt();
        // int c=obj.nextInt();
        obj.nextLine();

        Map<Integer,Integer> hm=new HashMap<>();
        Map<Integer,Integer> hm1=new HashMap<>();

        String str=obj.nextLine();
        String[] arr=str.split(" ");

        for(int i=0;i<arr.length;i++){
            String[] arr1=arr[i].split(":");
            int n1=Integer.parseInt(arr1[0]);
            int n2=Integer.parseInt(arr1[1]);
            // System.out.println(n1 +" "+ n2);
            // System.out.println(n2);
            hm.put(n1,n2);
        }
        for(int i=20;i>=1;i/=2){
            while(mon >= i &&hm.getOrDefault(i, 0) > 0){ //mon >(=) i is important to check 1
                mon-=i;
                hm.put(i,hm.getOrDefault(i,0)-1);
                hm1.put(i,hm1.getOrDefault(i,0)+1);
            }

        }
        // Iterator<Map.Entry<Integer,Integer>> enties=hm1.entrySet().iterator();
        // System.out.print("{");
        List<String> list=new ArrayList<>();
        // list.add("{");
        int prod=1;
        for(int i=20;i>=1;i/=2){

            if(hm1.getOrDefault(i, 0) != 0){ // we are using to eliminate null values as 0!=null
                list.add(i + ":" + hm1.get(i));
                prod*=i*hm.get(i);
            }
        }
        if(prod != mon){
            System.out.println("Insufficient Amount/Notes");
        }
        // list.add("}");
        else{
            System.out.println("{" + String.join(",",list)+"}");
        }

    }
}
//43
//20:3 10:2 5:4 2:1 1:5
//{20:2,2:1,1:1}