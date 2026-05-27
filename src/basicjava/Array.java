package basicjava;
import java.util.Scanner;


public class Array {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of array:");
       int arraySize=sc.nextInt();
       int[] arr=new int[arraySize];
        
            System.out.println("enter array elements :");
            for(int i=0;i<=arraySize-1;i++)
            {
            	arr[i]=sc.nextInt();
            }
            for(int i=0;i<arraySize;i++)
            {
            	System.out.println(arr[i]);

	}

}
}