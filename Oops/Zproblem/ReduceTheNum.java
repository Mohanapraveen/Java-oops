package Oops.Zproblem;

import java.util.*;
class ReduceTheNum {
    public static void main(String[] args) {
        String str="143219";
        int k=3;

        Stack<Integer> s=new Stack<>();
        for(char ch :str.toCharArray()){
            int num=Integer.parseInt(String.valueOf(ch));
            if(!s.isEmpty() && s.peek() > num && k > 0){
                s.pop();
                k--;
            }
            s.push(num);
        }
        while(k-- > 0 && !s.isEmpty()){
            if(!s.isEmpty()){
                s.pop();
            }
        }

        StringBuilder sb=new StringBuilder();
//        you are not popping elements from the stack.
//You're iterating over the stack using a for-each loop, which iterates in insertion order (i.e., bottom to top of the stack).
//
//This is a feature of Stack because it extends Vector, and Vector maintains insertion order when using a for-each loop.
        for(int digit : s){
            sb.append(digit);
            // 012 → becomes 12
            // num1=num1*10 + digit; You lose the leading 0, which is wrong if you care about formatting.
        }
        System.out.println(sb.toString());

        // System.out.println(s.size());
//        int num1=0;
        // while(!s.isEmpty()){
        //     int rem=s.pop();
        //     num1=num1*10 + rem;
        // }
        // // System.out.println(num1);
        // int temp=0;
        // while(num1!=0){
        //     int rem=num1%10;
        //     temp=temp*10 + rem;
        //     num1/=10;
        // }
        // System.out.println(temp);

    }
}