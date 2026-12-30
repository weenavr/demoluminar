package practise;

import java.util.Scanner;

public class AverageValue {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("enter a number");
		
		int sum =0;
		
		for(int i=1;i<=10;i++) {
		
		int num =sc.nextInt();
		sum=sum+num;

	}
	double avg =sum/10.0;
	System.out.println("Average of numbers = "+avg);

}
}
