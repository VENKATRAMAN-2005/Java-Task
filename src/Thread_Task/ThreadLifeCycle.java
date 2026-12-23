package Thread_Task;

public class ThreadLifeCycle extends Thread{
public void run(){
		System.out.println("Products Loading....");
	   try {
		Thread.sleep(2000);
		System.out.println("Click and Buy the Products");
	} catch (InterruptedException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	   
	}
public static void main(String[]args) {
ThreadLifeCycle t1=new ThreadLifeCycle();
t1.start();
}
}
