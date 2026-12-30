package practise;

import java.util.Scanner;

public class CountChar {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Write something");
		String s = sc.next();
		int count =s.length();
		System.out.println("total characters = "+count);

	}

}
