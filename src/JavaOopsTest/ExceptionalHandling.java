package JavaOopsTest;

import java.util.Scanner;

public class ExceptionalHandling {
	

    public static void main(String[] args) {
    	
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two numbers:");

        int a = sc.nextInt();
        int b = sc.nextInt();
        try {

            int result = a / b;

            System.out.println("Result: " + result);

        } 
        catch (ArithmeticException e) {

            System.out.println("Cannot divide by zero");
            System.out.println("Exception: " + e);

        }
    }
}
