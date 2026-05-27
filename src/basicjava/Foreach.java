package basicjava;

import java.util.Scanner;


public class Foreach {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the array size :");
		int size=sc.nextInt();
		String[]names=new String[size];
		System.out.println("Enter the names:");
		sc.nextLine();
		for(int i=0;i<size;i++)
		{
			names[i]=sc.nextLine();
			
		}
		for(String temp:names)
		{
			System.out.println(temp);
		}
	}

}
