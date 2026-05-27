package basicjava;
import java.util.Scanner;
public class Stringmethods {
	

	public static void main(String[] args) {
		// String Methods
		
		String s="Hello";
		String s1="Feb Batch";
		String s2="hello";
		
		//concat()
		System.out.println(s.concat(s1));
		
		//equals()
		System.out.println(s.equals(s2));
		System.out.println(s.equalsIgnoreCase(s2));
		
		//contains()
		System.out.println(s1.contains("Feb"));
		
		//toUppercase()
		System.out.println(s1.toUpperCase());
		
		//tolowercase()
		
		System.out.println(s.toLowerCase());
		
		//length()
		System.out.println(s.length());
		
		//startswith & endswith
		
		System.out.println(s1.startsWith("Feb"));
		System.out.println(s1.endsWith("batch"));
		
		//trim()
		String s3="     hi";
		System.out.println(s3.trim());
		
		//replace()"
		System.out.println(s1.replace("feb","march" ));
		
		//tocharArray()
		String s4="Testing";
		char[] c=s4.toCharArray();
		for(char temp:c)
		{
			System.out.println(temp);
		}
		
		//split()
		
		String s5="welcome to luminar";
		String[] st=s5.split("")
		for(String temp1:st)
		{
			System.out.println(temp1);
		}
		//substring()
		System.out.println(s5.substring(3,5));

	}

}
