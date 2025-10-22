package com.scratch;

public class RotateArray {

	public static void main(String[] args) {
		int[] nums = {1,2,3,4,5,6,7};
		int k = 4;
		
		System.out.println("before: ");
		for (int num : nums) {
			System.out.print(num + " ");
		}
		System.out.println("\n");
		
		RotateArray rotateArray = new RotateArray();
		nums = rotateArray.rotate(nums, k);
		
		System.out.println("after: ");
		for (int num : nums) {
			System.out.print(num + " ");
		}

	}

	private int[] rotate(int[] nums, int k) {
		
		for(int i = 0; i < k; i++) {
			int[] rotated = new int[nums.length];

			for(int j = 0; j < nums.length; j++) {
				int rotatedPos = j-1;
				if(rotatedPos < 0) {
					rotatedPos = nums.length-1;
				}
				
				rotated[j] = nums[rotatedPos];
			}
			
			nums = rotated;
		}
		
		return nums;
	}

}
