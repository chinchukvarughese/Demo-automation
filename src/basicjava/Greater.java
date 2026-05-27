package basicjava;

public class Greater {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=10;
		int b=15;
		int c=5;
	if( (a>b) && (b>c))
	{
		System.out.println("a is greatest number");	
	}
	else if ((b>c) && (b>a))
	{
		System.out.println("b is greatest number");
	}
	else
	{
		System.out.println("c is grestest number");
	}
	}

}
