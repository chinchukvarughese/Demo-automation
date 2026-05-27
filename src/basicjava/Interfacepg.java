package basicjava;

interface Bike{
	public void acceleration();
	public void speed();
	
}
interface Vechicle{
	public void milage();
	
}
class Splendor implements Bike,Vechicle{

	@Override
	public void milage() {
	System.out.println("milage");
		
	}

	@Override
	public void acceleration() {
		System.out.println("acceleration");
		
	}

	@Override
	public void speed() {
	 System.out.println("speed");
		
	}

}
public class Interfacepg {

	public static void main(String[] args) {
		Splendor s1=new Splendor();
		s1.acceleration();
		s1.milage();
		s1.speed();
		
	}
}