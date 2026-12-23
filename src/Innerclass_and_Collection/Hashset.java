package Innerclass_and_Collection;

import java.util.HashSet;

public class Hashset {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		HashSet<Integer>set=new HashSet();
		
		set.add(2);
		set.add(3);
		set.add(4);
		set.add(3);
		set.add(5);
		set.add(6);
		set.add(3);
		set.add(1);
		set.add(7);
		set.add(0);
		
		for(int n :set) {
			System.out.println(n);
		}
	}

}
