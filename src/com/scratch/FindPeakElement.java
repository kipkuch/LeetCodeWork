package com.scratch;

public class FindPeakElement {

	public static void main(String[] args) {
		int[] nums1 = { 1, 2, 3, 1 };
		int[] nums2 = { 1, 2, 1, 3, 5, 6, 4 };
		int[] nums3 = { 3, 2, 1 };
		int[] nums4 = { 1, 2, 3 };
		int[] nums5 = { 1, 1, 1, 1, 1 };
		int[] nums6 = { 2 };
		FindPeakElement findPeakElement = new FindPeakElement();
		
		System.out.println(findPeakElement.findPeakElement(nums1));
		System.out.println(findPeakElement.findPeakElement(nums2));
		System.out.println(findPeakElement.findPeakElement(nums3));
		System.out.println(findPeakElement.findPeakElement(nums4));
		System.out.println(findPeakElement.findPeakElement(nums5));
		System.out.println(findPeakElement.findPeakElement(nums6));

	}

	private int findPeakElement(int[] nums) {
		int peakIndex = -1;
		int peak = -1;
		
		for(int i = 0; i < nums.length ; i++) {
			int leftIndex = i-1;
			int rightIndex = i+1;
			
			boolean leftCompare = true;
			boolean rightCompare = true;
			
			if(leftIndex < 0) { 
				leftCompare = false;
			}
			
			if(rightIndex >= nums.length) {
				rightCompare = false;
			}
			
			if(leftCompare && rightCompare) {
				if(nums[i] > nums[leftIndex] 
				&& nums[i] > nums[rightIndex]) {
					return i;//this is a peak
				}
			} else if(leftCompare) {
				if(nums[i] > nums[leftIndex]) {
					return i;//this is a peak
				}
			} else if(rightCompare) {
				if(nums[i] > nums[rightIndex]) {
					return i;//this is a peak
				}
			}
		}
		
		return peakIndex;
	}

}
