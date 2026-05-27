package basicjava;

import java.util.Scanner;

public class Integervalues {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int arraySize=sc.nextInt();
		int[] ar=new int[arraySize];
		int pc=0;
		int nc=0;
		int zc=0;
		
		for(int i=0;i<arraySize;i++) {
			ar[i]=sc.nextInt();
			
			if(ar[i]>0)
			{
				pc++;
			}
			else if(ar[i]<0)
			{
				nc++;
			}
			else
			{
				zc++;
			}
		}
		System.out.println("Count of positive numbers :"+pc);
		System.out.println("Count of negative numbers :"+nc);
		System.out.println("Count of positive numbers :"+zc);
	}

}
