package JavaOopsTest;

public class SwappedNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        int a = 10, b = 20, temp;

        temp = a;
        a = b;
        b = temp;

        System.out.println("A = " + a);
        System.out.println("B = " + b);
	}

}
