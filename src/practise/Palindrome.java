package practise;

import java.util.Scanner;

public class Palindrome {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a word");
		String s = sc.next();
		
	String reverse ="";
	
	for(int i=s.length()-1;i>=0;i--) {
		reverse =reverse+s.charAt(i);
	}
		//System.out.println(reverse);
		if(s.equals(reverse)) {
			System.out.println("Palindrome");
		}else {
			System.out.println("not a palindrome");
		}
	}
		
		

	}


