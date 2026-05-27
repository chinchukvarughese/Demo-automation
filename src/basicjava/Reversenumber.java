package basicjava;

public class Reversenumber {

	public static void main(String[] args) {
		int num=4567;
		int reverse=0;
		int rem=0;
		
		while (num>0) 
			{
	           rem=num%10; 
	           reverse= reverse*10+rem;
	            num=num/10;
		}
System.out.println("reverserd number"+reverse);
	}

}
