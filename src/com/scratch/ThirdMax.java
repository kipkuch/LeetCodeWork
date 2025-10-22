package com.scratch;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class ThirdMax {
	
	public int thirdMax(int[] nums) {
		nums = removeDuplicates(nums);
        nums = sortReverse(nums);
        
		if (nums.length < 3) {
			return nums[0];
		}
		return nums[2];
    }

	private int[] removeDuplicates(int[] nums) {
		Set<Integer> set = new HashSet<>(Arrays.asList(convertToNonPrimitiveIntegerArray(nums)));
		
		return convertToPrimitiveIntegerArray(set
				.stream()
				.collect(Collectors.toList())
				.toArray(new Integer[] {} )
				);
	}

	private Integer[] convertToNonPrimitiveIntegerArray(int[] nums) {
		Integer[] integerArray = Arrays.stream(nums)
				.boxed()
				.toArray(Integer[]::new);
		return integerArray;
	}
	
	private int[] convertToPrimitiveIntegerArray(Integer[] nums) {
		int[] intArray = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            intArray[i] = nums[i]; // Unboxing Integer to int
        }
        return intArray;
	}

	private int[] sortReverse(int[] nums) {
		Integer[] npnums = convertToNonPrimitiveIntegerArray(nums);
		Arrays.sort(npnums, Collections.reverseOrder());
		return convertToPrimitiveIntegerArray(npnums);
	}

	public static void main(String[] args) {
		int[] arr = new int[] {2,2,3,1};
		ThirdMax tm = new ThirdMax();
		System.out.println(tm.thirdMax(arr));
		

	}

}
