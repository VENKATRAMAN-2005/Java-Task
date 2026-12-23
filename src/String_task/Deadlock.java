package String_task;

public class Deadlock {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str1="laptop";
		String str2="mobile";
		
		Thread th1=new Thread(()->{
			
			synchronized(str1) {
				System.out.println("Thread 1 locked laptop");
			}
			try {
				Thread.sleep(1000);
			}
			catch(Exception e) {
				e.getMessage();
			}
			
			synchronized(str2) {
				System.out.println("Thread 1 locked mobile");
			}
		});
		
		Thread th2=new Thread(()->{
			synchronized(str2) {
				System.out.println("Thread 2 locked mobile");
			}
			try {
				Thread.sleep(100);
			}
			catch(Exception e) {
				e.getMessage();
			}
			
			synchronized(str1) {
				System.out.println("Thread 2 locked laptop");
			}

		});
		th1.start();
		th2.start();
	}

}
