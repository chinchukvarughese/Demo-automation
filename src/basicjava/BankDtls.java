package basicjava;

public class BankDtls {
	int accountNumber;
	String accountHolder;
	int balance;
	
	public BankDtls(int accountNumber,String accountHolder, int Balance)
	{
		this.accountNumber=accountNumber;
		this.accountHolder=accountHolder;
		this.balance=balance;
	}
	
	public void displayDetails()
	{
		System.out.println("Account number:" +accountNumber);
		System.out.println("Account holder name:"+accountHolder);
		System.out.println("Final balance is :"+balance);
		
	}

	public static void main(String[] args) {
		BankDtls account1=new BankDtls(26747871,"anu",89709);
		account1.displayDetails();

	}

}
