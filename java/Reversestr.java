import java.util.*;
public class Reversestr {
    public static void main(String args[]){
        StringBuilder sb=new StringBuilder("harshu");
        for(int i=0;i<sb.length()/2;i++){
            int front=i;
            int back=sb.length()-1-i;//5-1-0=>4
            char frontchar=sb.charAt(front);//which char on the place in string
            char backchar=sb.charAt(back);
            sb.setCharAt(front, backchar);
            sb.setCharAt(back, frontchar);
        }
        System.out.println(sb);
    }
    
    
}
