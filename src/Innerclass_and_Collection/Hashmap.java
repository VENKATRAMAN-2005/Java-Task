package Innerclass_and_Collection;

import java.util.HashMap;
import java.util.Map;

public class Hashmap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
   HashMap<String,Integer> map=new HashMap();
   
   map.put("Tanjiro", 101);
   map.put("Asta", 102);
   map.put("Yuno", 103);
   
   for(Map.Entry<String,Integer> entry :map.entrySet()) {
	   
	   System.out.println(entry.getKey() +"="+entry.getValue());
   }
	}

}
