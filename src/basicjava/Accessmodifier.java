package basicjava;

public class Accessmodifier {
	
	private String insti;
	int marks;
	protected String quali;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Accessmodifier ob=new Accessmodifier();
		ob.insti="Luminar";
		ob.quali="Mca";
		System.out.println("Institute: " + ob.insti);
        System.out.println("Qualification: " + ob.quali);
		

	}

}
