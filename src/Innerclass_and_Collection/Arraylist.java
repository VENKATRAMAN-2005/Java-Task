package Innerclass_and_Collection;

import java.util.ArrayList;

public class Arraylist {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
  ArrayList<String> list=new ArrayList();
  
  list.add("Tanjiro");
  list.add("Naruto");
  list.add("Asta");
  list.add("Yuno");
  list.add("Eren");
  
  for(String str:list) {
	  System.out.println(str);
  }
	}

}
