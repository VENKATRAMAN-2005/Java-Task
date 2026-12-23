package Thread_Task;

public class FoodOrder extends Thread{

	synchronized void food() {
		try {
			System.out.println("The Food is not ready...");
			Thread.sleep(2000);
			wait();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		}
 synchronized void cheif() {
	 notify();
	 System.out.println("The food is ready");
 }
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
  FoodOrder obj1=new FoodOrder();
  FoodOrder obj2=new FoodOrder();
  obj1.food();
  obj1.cheif();
	}

}
