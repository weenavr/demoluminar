package practiseprogram1;

import java.util.Scanner;

interface Bank{
	
	void accountDetails();
	void balance();
	void withdraw();
	void deposit();
}

public class SBIBank implements Bank {
	
	String name;
	String accNo;
	static final String bankName="SBI";
	double minBalance=500;
	
	double balance=1000;
	
	
	Scanner sc =new Scanner(System.in);
	

	@Override
	public void accountDetails() {
		System.out.println("Account details");
		
		System.out.println("Enter Name: ");
		 name =sc.next();
		System.out.println("Enter Account Number: ");
	 accNo=sc.next();
		
		System.out.println("Name: "+name);
		System.out.println("Account number: "+accNo);
		System.out.println("Bank name: "+bankName);
	}



	

	@Override
	public void balance() {
	
		System.out.println("Current Balance = "+balance);
		
	}

	@Override
	public void withdraw() {
		System.out.println("Enter withdrawl amount:");
		double amount =sc.nextDouble();
		
		if(balance-amount>=minBalance) {
			balance =balance-amount;
			System.out.println("Withdrawl successfull");
		}else {
			System.out.println("Minimum balance should be maintained");
		}
		
		System.out.println("Balance= "+balance);

	}

	@Override
	public void deposit() {
		
		System.out.println("Enter Deposit Amount");
		
		double amount =sc.nextDouble();
		balance =balance+amount;
		
		System.out.println("Deposit successfull");
		System.out.println("Balance= "+balance);
		
		
		
	}
	
	public static void main(String[] args) {
		
		
		SBIBank sbi=new SBIBank();
		
		
		sbi.accountDetails();
		sbi.balance();
		sbi.withdraw();
		sbi.deposit();
		sbi.balance();
	}

}
