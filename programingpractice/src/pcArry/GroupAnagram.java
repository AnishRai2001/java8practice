package pcArry;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import takeUForward_ARRAYS.GroupAnagrams;

public class GroupAnagram {
	
	public static List<List<String>>groupAnagram(String[] strs){
		
		Map<String,List<String>>map=new HashMap<>();
		
		for(String str:strs) {
			
			char [] ch=str.toCharArray();
			Arrays.sort(ch);
			String key=new String(ch);
			
		    map.putIfAbsent(key, new ArrayList<>());
            map.get(key).add(str);
		}
		return new ArrayList<>(map.values());
	}


	
	public static void main(String[] args) {
		
        String[] strs = {"eat", "tea", "cat", "tac"};

        System.out.println(groupAnagram(strs));
        
	
	}

}
