package Collection;
class Signal1 extends Thread{
	
	
	
	@Override
	public void run() {
		
		try {
			System.out.println("Red-stop");
			System.out.println("5 seconds");
			Thread.sleep(5000);
			System.out.println("Yellow-Wait");
			System.out.println("2 seconds");
			Thread.sleep(2000);
			System.out.println("Green-Go");
			System.out.println("5 seconds");
			Thread.sleep(5000);
			
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
	}
}
	

public class SignalRules {

	public static void main(String[] args) throws InterruptedException {
		Signal1 s= new Signal1();
		s.start();
	
		
	}
	

}
