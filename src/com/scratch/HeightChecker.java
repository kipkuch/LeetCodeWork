package com.scratch;

public class HeightChecker {
	private int[] deepCopy(int[] src) {
		int[] dest = new int[src.length];
		for (int i = 0; i < src.length; i++) {
			dest[i] = src[i];
		}
		return dest;
	}
	
	private int[] order(int[] heights) {
		int[] ordered = deepCopy(heights);
		
		boolean done = false;
		int lastIndex = heights.length - 1;
		int index = 0;
		
		while(!done) {
			//load current and previous values
			int curr = ordered[index];
			
			int prev = 0;
			if(index > 0) {
				prev = ordered[index - 1]; 
			} else {
				prev = ordered[index];
			}
			
			//compare and switch if necessary
			if(prev > curr) {
				ordered[index] = prev;
				ordered[index - 1] = curr;
			}

			//check if done and increment
			if(index < lastIndex) {
				index ++;
			} else {
				index = 0;
				done = checkDone(ordered);
			}
		}
		
		return ordered;
				
	}
    
    private boolean checkDone(int[] ordered) {
		int prev = ordered[0];
		
		for(int curr : ordered) {
			if(curr < prev) {
				return false;
			}
			prev = curr;
		}
		
		return true;
	}

	public int heightChecker(int[] heights) {
        int[] ordered = order(heights);
        
        int count = 0;
        for(int i = 0; i < heights.length; i++) {
            if(ordered[i] != heights[i]) {
                count ++;
            }
        }
        
        return count;
    }
    
	public static void main(String[] args) {
		HeightChecker hc = new HeightChecker();
		int[] heights = { 1, 1, 4, 2, 1, 3 };
		System.out.println(hc.heightChecker(heights));
	}
}
