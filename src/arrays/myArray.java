package arrays;

import java.util.Scanner;

public class myArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		System.out.println("enter array size");
		int size =sc.nextInt();
		int[] ar =new int[size];
		
		int sum =0;
		for(int i=0;i<size;i++) {
			
			ar[i]=sc.nextInt();
			sum=sum+ar[i];
			
		}
		
		System.out.println("sum of numbers ="+sum);

	}

}
