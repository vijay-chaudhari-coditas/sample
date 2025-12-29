package sample;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GroupPeople {
	
	public static List<List<Integer>> groupThePeople(int[] groupSizes) {
		List<List<Integer>> resultList = new ArrayList<List<Integer>>();
		Map<Integer, List<Integer>> map = new HashMap<Integer, List<Integer>>();
		for(int i=0; i<groupSizes.length; i++) {
			if(map.containsKey(groupSizes[i])) {
				if(map.get(groupSizes[i]).size() == groupSizes[i]) {
					resultList.add(map.get(groupSizes[i]));
					List<Integer> group = new ArrayList<Integer>();
					group.add(i);
					map.put(groupSizes[i], group);
				}
				else {
					List<Integer> group = map.get(groupSizes[i]);
					group.add(i);
					map.put(groupSizes[i], group);
				}
			}
			else {
				List<Integer> group = new ArrayList<Integer>();
				group.add(i);
				map.put(groupSizes[i], group);
			}
		}
		for(int key: map.keySet()) {
			resultList.add(map.get(key));
		}
		
		return resultList;
	}
	
//	public static int singleNumber(int[] nums) {
//        Arrays.sort(nums);
//        for(int i=0; i<nums.length; i=i+3) {
//        	if(i+2 >= nums.length) return nums[i];
//            if(nums[i] != nums[i+2]) return nums[i];
//        }
//        return 0;
//        
//    }
//	
    public static int[] singleNumber(int[] nums) {
       Arrays.sort(nums);
       List<Integer> res = new ArrayList<Integer>();
       int i = 0;
       while(i<=nums.length-1) {
    	   if(i == nums.length-1 || nums[i] != nums[i+1]) {
    		   res.add(nums[i]);
    		   i++;
    	   } else {
    		   i+=2;
    	   }
       }
       return new int[] {res.get(0), res.get(1)};
    }
	
	public static void main(String[] args) {
		int[] res = singleNumber(new int[]{1,2,3,4,5,6,3,1,2,5});
		System.out.println(res[0] + " " + res[1]);
	}
}
