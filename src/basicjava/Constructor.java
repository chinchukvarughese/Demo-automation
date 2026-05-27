package oopspkg;

public class Constructor {
	
	int conId;
	String conName;
	public Constructor(int conId,String ConName)
	{
		this.conId=conId;
		this.conName=conName;
	}
	public void prntdtls()
	{
		System.out.println(conId+conName);
	}
	public static void main(String[] args) {
		Constructor ob1=new Constructor(101,"abc");
		ob1.prntdtls();
		
		Constructor ob2=new Constructor(102,"def");
		ob2.prntdtls();

	}

}
