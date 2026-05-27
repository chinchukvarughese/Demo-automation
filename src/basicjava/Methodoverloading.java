package basicjava;


public class Methodoverloading {

	public void add()
	{
		int a=10, b=20;
		int c=a+b;
		System.out.println(c);
	}
	
	public void add(int a, int b)
	{
		int c=a+b;
		System.out.println(c);
	}
	public void add(double a,double b) {
		double c=a+b;
		System.out.println(c);
	}
	public static void main(String[] args) {
		Methodoverloading ob=new Methodoverloading();
		ob.add();
		ob.add(25,30);
		ob.add(25.5,12.5);

	}

}
