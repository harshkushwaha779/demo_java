import java.util.*;
public class Rec {
//         public static void printnumbers(int n){
//         if(n==0){
//             return;
//         }

// System.out.println(n); 
// printnumbers(n-1);
//     }
//     public static void main(String[] args) {
//         int n=5;
//         printnumbers(n);
//     }
// }
 public static void printnumbers(int n){
        if(n==6){
            return;
        }

System.out.println(n); 
printnumbers(n+1);
    }
    public static void main(String[] args) {
        int n=1;
        printnumbers(n);
    }
}
