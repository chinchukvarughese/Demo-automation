package basicjava;

public class Operators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// Arithmectic operators
		
		int a=20;
		int b=10;
		
		System.out.println("value of a+b="+(a+b));
		System.out.println("value of a-b="+(a-b));
		System.out.println("value of a*b="+(a*b));
		System.out.println("value of a/b="+(a/b));
		System.out.println("value of a%b="+(a%b));
		
		//Relational operators
		
		System.out.println("value of a>b="+(a>b));	
		System.out.println("value of a<b="+(a<b));
		System.out.println("value of a==b"+(a==b));
		System.out.println("value of a<=b"+(a<=b));
		System.out.println("value of a>=b"+(a>=b));
		System.out.println("value of a!=b"+(a!=b));
		
		//Assignment operators
		
		System.out.println(a+=b); //a=a+b 20+10 a=30
		System.out.println(a-=b); //a=a-b 30-10 a=20
		System.out.println(a*=b);
		System.out.println(a/=b);
		
		//logical operators
		
		String userName="Abc";
		String password="abc123";
		System.out.println((userName=="Abc")&&(password=="abc123"));
		System.out.println((userName=="Abc")||(password=="abc123"));
		System.out.println((userName=="Abc1"));
				
		
		//unary operators :++ -- pre-increment&post-increment
		
		int V3=4;
		System.out.println(V3++); //4 then value change value v3 5
		System.out.println(++V3); //6 
		System.out.println(V3--);
		System.out.println(--V3);
		
		
		//Ternary operators
		//variable name=condition?expression1:expression2
		
		int c1=10,c2=20;
		String s1=c1>c2?"c1 is greater":"c2is greater";
		System.out.println(s1);	
	}

}
