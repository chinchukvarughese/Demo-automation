package basicjava;

public class Amstrong {

	public static void main(String[] args) {
		int n=153;
		int temp=n;//153
		int sum=0;
		int rem=0;
		
		while(n>0)// 153 15 10
		{
			rem=n%10;// 3 5 1
			sum=sum+rem*rem*rem; //0+27=27 27+125=152 152+1=153
			n=n/10;
		}
		
		if(sum==temp)
		{
			System.out.println("entered no is an amstrong");
		}
		else
		{
			System.out.println("entered no is not an amstrong");
		}
		
	}

}
