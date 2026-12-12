package JavaOopsTest;

public class Stringlength {
	public static void main(String[] args) {
        String s = "Java";
        int count = 0;

        for (char ch : s.toCharArray()) {
            count++;
        }

        System.out.println("Characters: " + count);
    }
}
