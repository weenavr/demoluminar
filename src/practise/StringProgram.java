package practise;

import java.util.Scanner;

public class StringProgram {

	public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.println("Write something");
String s = sc.next();

if(s.endsWith("language")){
	System.out.println("String ends with language");
}else {
	System.out.println("String doesnot ends with language");
	
}
	}

}
