import java.util.*;
public class MulF {
    public static int multiplication(int a,int b){
return a*b;
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int multiplication=multiplication(a, b);
        System.out.println("product of 2 numbers is :" +multiplication);
    }
    
}
