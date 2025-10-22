package com.scratch;

import java.util.ArrayList;
import java.util.List;

public class MergeIntervals {
	public static void main(String[] args) {
		int[][] intervals = new int[][] { { 1, 3 }, { 2, 6 }, { 8, 10 }, { 15, 18 } };
				
		MergeIntervals overlappingIntervals = new MergeIntervals();
		int[][] mergedIntervals = overlappingIntervals.merge(intervals);
		for (int i = 0; i < mergedIntervals.length; i++) {
			System.out.println("[" + mergedIntervals[i][0] + ", " + mergedIntervals[i][1] + "]");
		}
				
	}

	private int[][] merge(int[][] intervals) {
		List<int[]> mergedIntervals = new ArrayList<>();
		
		// Iterate through the intervals
		for(int i = 0; i < intervals.length; i ++) {
			int[] currentInterval = intervals[i];
			boolean isMerged = false;
			for(int j = 0; j < intervals.length; j ++) {
				int currMin = currentInterval[0];
				int currMax = currentInterval[1];
				
				int[] testInterval = intervals[j];
				int testMin = testInterval[0];
				int testMax = testInterval[1];
				
				if(currMin != testMin && currMax != testMax) {
					if((testMin >= currMin) && (testMin <= currMax)) {
						int[] newInterval = new int[]{currMin, testMax};
						if(!containsInterval(mergedIntervals, newInterval)) {
							mergedIntervals.add(newInterval);
						}
						isMerged = true;
					}
					
					else if((testMax >= currMin) && (testMax <= currMax)) {
						int[] newInterval = new int[]{testMin, currMax};
						if(!containsInterval(mergedIntervals, newInterval)) {
							mergedIntervals.add(newInterval);
						}
						isMerged = true;
					}
				}
			}
			
			if (!isMerged) {
				mergedIntervals.add(currentInterval);
			}
		}
		
		return mergedIntervals.stream().toArray(int[][]::new);
	}

	private boolean containsInterval(List<int[]> intervals, int[] interval) {
		for(int[] i : intervals) {
			if (i[0] == interval[0] && i[1] == interval[1]) {
				return true;
			}
		}
		
		return false;
	}

}
