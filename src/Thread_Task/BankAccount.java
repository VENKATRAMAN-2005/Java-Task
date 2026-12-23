package Thread_Task;

public class BankAccount extends Thread {
int balance=5000;
 synchronized void account1(int withdraw) {
	 if(balance>=withdraw) {
		 balance-=withdraw;
		 System.out.println("Balance:"+balance);
	 }
	 else {
		 System.out.println("insufficient balance");
	 }
 }
 synchronized void account2(int withdraw) {
	 if(balance>=withdraw) {
		 balance-=withdraw;
		 System.out.println("After the withdraw amount:"+balance);
	 }
	 else {
		 System.out.println("insufficient balance");
		 
	 }
 }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
     BankAccount obj=new BankAccount();
     obj.account1(4000);
     obj.account2(4000);
	}

}
