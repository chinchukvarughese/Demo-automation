package basicjava;
import java.util.Scanner;

public class Stringarray {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the array size :");
		int arraySize=sc.nextInt();
		String[]fruits=new String[arraySize];
		System.out.println("Enter the fruits:");
	    for(int i=0;i<arraySize;i++)
	    {
	    	fruits[i]=sc.next();
	    }
	    System.out.println("Entered fruits :");
	    for(int i=0;i<arraySize;i++)
	    {
	    	System.out.println(fruits[i]);
	    }
	}

}
