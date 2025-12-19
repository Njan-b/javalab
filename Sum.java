import java.util.Scanner;

public class Sum{
       public static void main(String args[]){
              Scanner sc = new Scanner(System.in);

              int a;
	      int b;
              int Sum;
              System.out.print("enter two numbers: ");

              a=sc.nextInt();
              b=sc.nextInt();
              Sum=a+b;
              System.out.print("sum of two numbers is" +Sum);

       }
}