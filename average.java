import java.util.Scanner;

public class average{
       public static void main(String args[]){
              Scanner sc = new Scanner(System.in);

              int a;
	      int b;
              int Sum;
              float average;
              System.out.print("enter two numbers: ");

              a=sc.nextInt();
              b=sc.nextInt();
              Sum=a+b;
              average=(Sum)/2;
              System.out.println("sum of two numbers is" +Sum);
              System.out.println("average of two numbers is" +average);


       }
}