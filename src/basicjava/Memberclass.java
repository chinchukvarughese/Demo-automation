package basicjava;
class Member{
	String name;
	int age;
	long phoneNum;
	String address;
	int sal;
	
	public void printDetails()
	{
		System.out.println("Name :"+name);
		System.out.println("Age :"+age);
		System.out.println("Mobile number :"+phoneNum);
		System.out.println("Address :"+address);
		System.out.println("Salary :"+sal);
	}
}
class Employee extends Member{
	String spec;
	
}
class Manager extends Member{
	String dept;
}
public class Memberclass {

	public static void main(String[] args) {
		Manager ob=new Manager();
		ob.name="Ammu";
		ob.age=23;
		ob.phoneNum=2345667891l;
		ob.address="kochi";
		ob.sal=50000;
		ob.printDetails();
		System.out.println("Department :"+(ob.dept="Testing"));
		

	}

}
