package com.scratch;

public class BinarySearch {
	public static void main(String[] args) {
		int[] nums = new int[] { 1, 3, 5, 7, 9, 11 };
        int target = 9;

        BinarySearch binarySearch = new BinarySearch();
        int result = binarySearch.binarySearch(nums, target);
        System.out.println(result);
	}

	private int binarySearch(int[] nums, int target) {
		int left = 0;
		int right = nums.length - 1;
		
		int iterations = 0;
		while(left <= right) {
			System.out.println("Iteration: " + iterations++);
			int mid = left + (int)Math.round(((double)right - (double)left)/2d);
			
			int maybe = nums[mid];
			if(maybe == target) {
				return mid;
			} else if(target < maybe) {
				right = mid - 1;
			} else if(target > maybe) {
				left = mid + 1;
			}
		}
		
		return -1;
	}

}
