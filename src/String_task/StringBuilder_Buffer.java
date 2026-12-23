package String_task;

public class StringBuilder_Buffer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		StringBuilder str1=new StringBuilder("hello");
		StringBuffer str2=new StringBuffer("hello world");
		
		System.out.println("Reverse String"+str2.reverse());
		System.out.println("Append the String"+str1.append("world"));
	}

}
