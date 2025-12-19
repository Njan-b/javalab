import java.util.Scanner;

public class indices{
       public static void main(String args[]){
              Scanner sc = new Scanner(System.in);
	      
              System.out.println("enter the number of elements");

              int n=sc.nextInt();
	      int arr[]=new int[n];

	      System.out.println("enter the array elements");
	      for (int i=0;i<n;i++){
		arr[i]=sc.nextInt();
              }

              System.out.println("the array elements are");
	      for (int i=0;i<n;i++){
		System.out.println(arr[i]);
              }

              System.out.print("Enter element to search: ");
              int key = sc.nextInt();

              for(int i=0;i<n;i++){
                 for(int j=i+1;j<n;j++){
                   if(arr[i]+arr[j]==key){
                      System.out.println("indices are " + i +", "+ j);
        	   }
                   else{
                      System.out.println("no such indices");
                   }
                 }
               }
        }
}