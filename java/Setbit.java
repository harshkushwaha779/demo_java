import java.util.*;
public class Setbit {
    public static void main(String[] args) {
       //0 ko 1 hoga 1 k 1 hi rhega
       int n=5;//0101
       int pos=0;
       int bitmask=1<<pos;
       int newnumber=bitmask|n;
       System.err.println(newnumber);  
    }
    
}
