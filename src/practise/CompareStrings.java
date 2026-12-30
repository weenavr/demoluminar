package practise;

import java.util.Scanner;

public class CompareStrings {

	public static void main(String[] args) {
		
		Scanner sc =new Scanner(System.in);
		System.out.println("enter a string");
		String s =sc.next();
		System.out.println("enter another string");
		String s1=sc.next();
		
		if(s.equals(s1)) {
			System.out.println("both strings are equal");
		}else {
			System.out.println("not equal");
		}

	}

}
