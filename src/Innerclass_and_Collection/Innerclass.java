package Innerclass_and_Collection;


	
 class car{
	public void outer() {
		System.out.println("Honda City");
	}
	 class engine {		
		public void inner(){
System.out.println("Four-Cylinder petrol turbo engine");
}
	}
}
public class Innerclass{
	
	public static void main(String[]args) {
		
		car obj1=new car();
		obj1.outer();
		
		car.engine obj2=obj1.new engine();
		obj2.inner();
	}
}
