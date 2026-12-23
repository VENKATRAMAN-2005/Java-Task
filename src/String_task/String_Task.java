package String_task;

import java.util.Scanner;

public class String_Task {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc=new Scanner(System.in);
		String word=sc.nextLine();
		
		int constants=0;
		int vowels=0;
		int spaces=0;
		
		
		for(int i=0;i<word.length();i++) {
			
			char ch=Character.toLowerCase(word.charAt(i));

			if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='o') {
				vowels++;
			}
			else if(ch=='a' && ch=='z')
			{
				constants++;
			}
			else if(ch==' ') {
				spaces++;
			}
		}
		System.out.println("vowels"+vowels);
		System.out.println("constants"+constants);
		System.out.println("spaces"+spaces);
	}

}
