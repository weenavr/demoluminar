package practiseprogram1;



interface Tvremote{
	
	 void volumeUp();
	 void voulmeDown();
	
}
interface smartTvRemote extends Tvremote{
	 @Override
	default void volumeUp() {
		System.out.println("Volume increased");
		
	}

	@Override
	default void voulmeDown() {
		System.out.println("Volume decreased");
		
	}

	 void voice();
}
public class TV implements smartTvRemote {
	
	
	@Override
	public void voice() {
		System.out.println("voice of smart tv");
		
	}

	void blutooth() {
		System.out.println("Blutooth connected");
		
	}
	
	void wifi() {
		System.out.println("wifi connected");
		
	}

	public static void main(String[] args) {
		TV tv =new TV();
		tv.voice();
		tv.blutooth();
		tv.volumeUp();
		tv.voulmeDown();
		tv.wifi();

	}

}
