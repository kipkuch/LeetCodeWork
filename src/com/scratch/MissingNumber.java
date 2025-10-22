package com.scratch;

public class MissingNumber {
	public static void main(String args[]) {
		int[] arr = new int[] {1, 2, 3, 5, 6};
		
		MissingNumber main = new MissingNumber();
		
		System.out.println("Missing number: " + main.findMissingNumber(arr));
		System.out.println("Missing number 2: " + main.findMissingNumber2(arr));
		
	}

	private String findMissingNumber(int[] arr) {
		int n = arr.length + 1;
        int sum = n * (n + 1) / 2;
        int arrSum = 0;
        for (int i = 0; i < arr.length; i++) {
            arrSum += arr[i];
        }
        return String.valueOf(sum - arrSum);
	}
	
	private String findMissingNumber2(int[] arr) {
		for(int i = 0; i < arr.length; i++) {
			if(arr[i] != i+1) {
				return "" + (i+1);
			}
		}
		return "" + -1;
	}

}
