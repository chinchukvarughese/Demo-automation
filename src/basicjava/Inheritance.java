package basicjava;

class Parent{
	int age;
	String name;
	
	public void parentMethod()
	{
		System.out.println("job");
	}
}
class Child extends Parent{
	
	int quli;
	public void childmethod()
	{
		System.out.println("Degree");
	}
}
public class Inheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Child ob=new Child();
		ob.childmethod();
		ob.parentMethod();
	}

}
