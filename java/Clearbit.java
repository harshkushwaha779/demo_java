import java.util.*;
public class Clearbit {
    public static void main(String[] args) {
       int n=5;//0101
       //1 ka 0 hoga, 0 ka 0 hi rhega
       int pos=2;
       int bitMask=1<<pos;
       int notBitMask=~(bitMask);
       int newNumber=notBitMask & n;
       System.out.println(newNumber);  
    }
    
} 