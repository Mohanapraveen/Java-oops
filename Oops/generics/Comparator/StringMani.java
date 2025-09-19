package Oops.generics.Comparator;
import java.util.*;
public class StringMani {

    public static void main(String[] args) {
        // System.out.println("Try programiz.pro");
        String str="adgwrivef";
        StringBuilder sb=new StringBuilder();
        for(char ch : str.toCharArray()){
//            if(!(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')){
//                sb.append(ch);
//            }
            if("aeiou".indexOf(ch) == -1){ // return -1 if string 
                sb.append(ch);
            }
        }
        str=sb.toString();
        System.out.println(str);

        // int num='a';
        // System.out.println(num);
        Map<Character,Integer> hm=new HashMap<>();
        for(char ch:str.toCharArray()){

            int num=((int)ch%9==0)?9:ch%9;
            hm.put(ch,num);
        }
        List<Map.Entry<Character,Integer>> list=new ArrayList<>(hm.entrySet());

        Collections.sort(list,(a,b) -> {
            // Integer.equals() checks actual numeric value, not memory address
            if(!a.getValue().equals(b.getValue())){ //if digit not equal == true
                return a.getValue()-b.getValue();// sort by digit sum
            }
            else{
                return a.getKey().compareTo(b.getKey());/// if same, sort alphabetically
            }
        });
        // Insert sorted entries into LinkedHashMap to main order which hashmap doesn't maintain
        Map<Character,Integer> Sortedmap=new LinkedHashMap<>();
        for(Map.Entry<Character,Integer> entry: list){
            Sortedmap.put(entry.getKey(),entry.getValue());
        }

        for(Map.Entry<Character,Integer> ent : Sortedmap.entrySet()){
            System.out.println("key:"+ent.getKey() + " value:" + ent.getValue());
        }
//Output:
//dgwrvf
//key:d value:1
//key:v value:1
//key:w value:2
//key:f value:3
//key:g value:4
//key:r value:6

        // Iterator<Map.Entry<Character,Integer>> ent=hm.entrySet().iterator();

        // while(ent.hasNext()){
        //     Map.Entry<Character,Integer> en=ent.next();
        //     System.out.println("key=" + en.getKey() + " value=" + en.getValue());
        // }
    }
}