package practise;

public class Stringtwo {

	public static void main(String[] args) {
		String s="java 3.0";
		int position =s.indexOf(" ");
		
		String result=s.substring(0, position)+" Tutorial"+s.substring(position);
		System.out.println(result);

	}

}
