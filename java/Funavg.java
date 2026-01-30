  import java.util.*;
 public class Funavg{
public static int averageCalculator(int a,int b) {
    
    int average=(a+b)/2;
    return average;
}
  public static void main(String args[]){
      Scanner sc=new Scanner(System.in);
    
    int a=sc.nextInt();
    int b=sc.nextInt();
    int average=averageCalculator(a,b);
System.out.println(average);
}
 }
