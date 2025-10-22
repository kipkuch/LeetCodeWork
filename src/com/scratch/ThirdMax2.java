package com.scratch;

import java.util.HashSet;
import java.util.Set;

public class ThirdMax2 {
	
	public int thirdMax(int[] nums) {
		int max1 = Integer.MIN_VALUE, 
				max2 = Integer.MIN_VALUE, 
				max3 = Integer.MIN_VALUE;
		
		//remove duplicates
		Set<Integer> set = new HashSet<>();
		for(int num : nums) {
			set.add(num);
		}
		Integer[] intArr = set.toArray(new Integer[] {});
		
		
		//find 3 maximums
		for(int inth : intArr) {
			if(inth > max1) {
				max3 = max2;
				max2 = max1;
				max1 = inth;
			} else if(inth > max2) {
				max3 = max2;
				max2 = inth;
			} else if(inth > max3) {
				max3 = inth;
			}
		}
		
		//return result
		if(intArr.length < 3) {
			return max1;
		}
		
		return max3;
		
    }

	public static void main(String[] args) {
		int[] arr = new int[] {2,2,3,1};
		ThirdMax2 tm = new ThirdMax2();
		System.out.println(tm.thirdMax(arr));
		

	}

}
