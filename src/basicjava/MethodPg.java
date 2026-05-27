package basicjava;

public class MethodPg {

	public static void main(String[] args) {
		MethodPg ob=new MethodPg();
		ob.add();

	}
	// method without return type & without parameters
	
	public void add()
	{
		int a=10,b=20;
		int c=a+b;
		System.out.println(c);
	}
	
	//method without return type & with parameters
	
	public void sub(int a,int b) {
		int c=a-b;
		System.out.println(c);
	}
	
	public static void main(String[]args) {
		MethodPg ob=new MethodPg();
		ob.add();
		ob.sub(50, 25);
	}

}
