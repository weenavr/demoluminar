package practise;

import java.util.Scanner;

public class SumOIntegers {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);	
		int evenSum =0;
		int oddSum =0;
		
		System.out.println("How many numbers");
		int count =sc.nextInt();
		
		for(int i=1;i<=count;i++) {
			//System.out.println("Enter a number");
			int num =sc.nextInt();
		
		if(num%2==0) {
			evenSum =evenSum+num;
		
		}else {
			oddSum=oddSum+num;	
		}
		}
		System.out.println("Sum of Even numbers = "+evenSum);
		System.out.println("Sum of Odd numbers = "+oddSum);
	}

}
