package Oops.generics.CustomArrList;
import java.util.*;
public class CusArrList {
    private int[] data;
    private static int DEFAULT_SIZE=2;
    public int size=0; //size also acts as index
    public CusArrList(){
        this.data=new int[DEFAULT_SIZE];
    }
    public void add(int n){
        if(isFull()){
            resize();
        }
        data[size++]=n;
    }
    private int remove(){
        if(size<=0){
            System.out.println("List is Empty");
            return -1;
        }
        int removed=data[--size];// because index start with 0 not 1 as size is 2 means data[1]
//       size--;
        return removed;
////        size--;
//        System.out.println(size);
//        return data[size--];
    }
    private boolean isFull(){
        return data.length ==size;
    }
    private void resize(){
        int[] temp=new int[data.length * 2];

        for(int i=0;i<size;i++){
            temp[i]=data[i];
        }
        data=temp;
    }
    public void print(){
        for(int i=0;i<size;i++){
            System.out.print(data[i] + " ");
        }
        System.out.println();
//        for(int num:data){
//            System.out.print(num + " ");
//        }
    }

    public static void main(String[] args) {
        CusArrList list=new CusArrList();

//        list.add(10);
//        list.add(20);
        int num=10;
        for (int i = 0; i < num; i++) {
            list.add(i);
        }
        System.out.println(list.size);
//        System.out.println(list.size);
        list.print();
//        System.out.println(list.remove());
        System.out.println(list.remove());;
        list.print();
    }
}
