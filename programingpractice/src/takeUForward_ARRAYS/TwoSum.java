package takeUForward_ARRAYS;

import java.util.HashMap;
import java.util.Map;


public class TwoSum {
	public static void main(String[] args) {
		 
		int [] arr= {2,7,11,15};
		int target=9;
		
//		Map<Integer,Integer>map1=new HashMap<>();
//		
//		for(int i=0;i<arr.length;i++) {
//			int complement=target-arr[i];//
//			
//			if(map1.containsKey(complement)) {
//				System.out.println("indices" + map1.get(complement)+","+ i);
//				break;
//			}
//			map1.put(arr[i], i);
//			
//		}
		
		int left = 0;
        int right = arr.length - 1;
        
        while(left<right) {
        	int sum=arr[left]+arr[right];
        	
        	if(sum==target) {
        		System.out.println(left  + " "+ right);
        		break;
        		
        	}
        	else if(sum<target) {
        		left++;
        	}
        	else {
        		right--;
        	}
        }
     
		
	}

}
