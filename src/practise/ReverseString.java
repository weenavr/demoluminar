package practise;

public class ReverseString {

	public static void main(String[] args) {
		String s ="Testing training centre";
		
		String [] words=s.split(" ");
	
		for(int i=words.length-1;i>=0;i--) {
			System.out.print(words[i]+" ");
		}
	}
	

}
