package basicjava;
import java.util.Scanner;

public class Vowelcount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string :");
		String s=sc.nextLine();
		int vowelCount=0;
		
		char[] c=s.toCharArray();
		for(char temp:c)
		{
			if(temp=='a'||temp=='e'||temp=='i'||temp=='o'||temp=='u')
			{
				vowelCount++;
			}
		}
		System.out.println("Vowel count entered string :"+vowelCount);
	}

}
