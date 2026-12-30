package practise;

import java.util.Scanner;

public class CountWords {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("enter a string");
		String s =sc.nextLine();
		//String s="java is a programming language";
		
		String[] words=s.split("\\s+");
		
		int count =words.length;
		System.out.println("Number of words = "+count);
		 
	}

}
