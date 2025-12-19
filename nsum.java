import java.util.Scanner;

public class nsum{
       public static void main(String args[]){
              Scanner sc = new Scanner(System.in);

              int n;
              int Sum=0;
              
              System.out.println("enter the n numbers");
		
           
              n=sc.nextInt();
              for(int i=0;i<n;i++){
                 Sum=Sum+i;
              }
              System.out.print("sum of two numbers is" +Sum);

       }
}