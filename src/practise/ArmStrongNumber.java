package practise;

import java.util.Scanner;

public class ArmStrongNumber {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("enter a 3 digit number");
		int num =sc.nextInt();
		int original=num;
		int sum=0;
		
		while(num>0) {
			int digit=num%10;
			
			sum=sum+(digit*digit*digit);
			num=num/10;
		}
		if(sum==original) {
			System.out.println("ArmStrong Number");
			
		}else
			System.out.println("Not an ArmStrong Number");
		
	

	}

}
