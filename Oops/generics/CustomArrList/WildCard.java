package Oops.generics.CustomArrList;

import java.util.*;
// here T is numbers or its subclasses
public class WildCard<T extends Number> {
    private Object[] data;
    private static int DEFAULT_SIZE=2;
    public int size=0; //size also acts as index
    public WildCard(){
        this.data=new Object[DEFAULT_SIZE];
    }
    public void add(int n){
        if(isFull()){
            resize();
        }
        data[size++]=n;
    }
    private Object remove(){
        if(size<=0){
            System.out.println("List is Empty");
            return -1;
        }
        Object removed=data[--size];// because index start with 0 not 1 as size is 2 means data[1]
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
        Object[] temp=new Object[data.length * 2];

        for(int i=0;i<size;i++){
            temp[i]=data[i];
        }
        data=temp;
    }
    public void print(){
        for(int i=0;i<size;i++){
            Number num=(Number)data[i];
            System.out.print(num.intValue()+1+ " ");
        }
        System.out.println();
//        for(int num:data){
//            System.out.print(num + " ");
//        }
    }

    public static void main(String[] args) {
        WildCard<Integer> list=new WildCard<>();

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
