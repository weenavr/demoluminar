package practise;

import java.util.Scanner;

public class PrimeNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc =new Scanner(System.in);
		System.out.println("enter a positive integer");
		int num =sc.nextInt();
		boolean isPrime =true;
	
		if(num<=1) {
			isPrime=false;
		
			
		}else {
			for(int i=2;i<num;i++) {
				if(num%i==0) {
					isPrime=false;
					break;
				}
			}
		}
		if(isPrime) {
		System.out.println("PrimeNumber");
		
	}else {
		System.out.println("Not a PrimeNumber");
	}

}
}
