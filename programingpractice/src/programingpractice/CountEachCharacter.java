package programingpractice;

import java.util.HashMap;
import java.util.Map;

public class CountEachCharacter {
	public static void main(String[] args) {
		
	
//	int [] arr = {1,2,8,9,8,1,1};
//	
//	HashMap<Integer, Integer>map=new HashMap<>();
//	for(int num:arr) {
//		
//		map.put(num, map.getOrDefault(num, 0)+1);
//		
//	}
//	System.out.println(map);
		
		String str = "anishrai";

	HashMap<Character, Integer> map = new HashMap<>();
for(int i=0;i<str.length();i++) {
	char ch=str.charAt(i);
	  map.put(ch, map.getOrDefault(ch, 0) + 1);
}
		
//	for (char ch : str.toCharArray()) {
//		    map.put(ch, map.getOrDefault(ch, 0) + 1);
//		}

	System.out.println(map);
		

	}
	
	
}
