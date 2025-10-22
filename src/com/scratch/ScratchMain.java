package com.scratch;

import java.util.Arrays;

public class ScratchMain {
	
	public static void main(String[] args) {
		int[] nums = {1, 2, 3, 4, 5, 6};

        // Slice from index 1 to 4 (exclusive)
        int[] slice = Arrays.copyOfRange(nums, 1, 10);

        System.out.println(Arrays.toString(slice)); // Output: [2, 3, 4]
	}

}
