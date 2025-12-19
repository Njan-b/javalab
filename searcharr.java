import java.util.Scanner;

public class searcharr{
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

              boolean found = false;

              for(int i = 0; i < n; i++) {
                 if(arr[i] == key) {
                    System.out.println("Element found at position: " + (i + 1));
                    found = true;
                    break;
                 }
              }

              if(!found) {
                System.out.println("Element not found in the array.");
              }

       }
}
