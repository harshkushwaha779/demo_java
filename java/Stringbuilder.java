import java.util.*;
public class Stringbuilder {
    public static void main(String args[]){
        StringBuilder sb = new StringBuilder("Thala");
        System.out.println(sb);
       // char at index 0
        System.out.println(sb.charAt(3));
       // set char at index 0
        sb.setCharAt(0,'K');
        System.out.println(sb);
       // insertion of character
        sb.insert(0,'P');
       System.out.println(sb);
        //delete the characters in string
        sb.delete(1,3);
        System.out.println(sb);
        //appending the character(last me jodna)
        sb.append("i");
        System.out.println(sb);
        //length of string
        System.out.println(sb.length());
        
        

    }
}
    

