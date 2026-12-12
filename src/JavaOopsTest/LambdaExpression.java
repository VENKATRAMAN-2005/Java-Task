package JavaOopsTest;


	public class LambdaExpression{
		interface Greeting {
	    void message();
	}
	

public class Lambda{

	    public static void main(String[] args) {

	        Greeting g = () -> System.out.println("Welcome!");

	        g.message();
	    }
}
}



