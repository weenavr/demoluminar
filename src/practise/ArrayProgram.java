package practise;

public class ArrayProgram {

	public static void main(String[] args) {
		int[] arr= {10,19,20,48,70};
		
		int largest=arr[0];
		
		for(int i=1;i<arr.length;i++) {
			if(arr[i]>largest) {
				largest=arr[i];
			}
			
		}
		System.out.println("largest number is "+largest);

	}

}
