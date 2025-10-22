package com.scratch;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class LongestSubstring {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> set = new HashSet<>();
        int left = 0, maxLength = 0;

        for (int right = 0; right < s.length(); right++) {
            while (set.contains(s.charAt(right))) {
                set.remove(s.charAt(left));
                left++;
            }
            set.add(s.charAt(right));
            maxLength = Math.max(maxLength, right - left + 1);
        }
        
        return maxLength;
    }

    public static void main(String[] args) {
        LongestSubstring solution = new LongestSubstring();
        System.out.println(solution.lengthOfLongestSubstring("abcabcbb")); // Output: 3 ("abc")
        System.out.println(solution.lengthOfLongestSubstring("bbbbb"));    // Output: 1 ("b")
        System.out.println(solution.lengthOfLongestSubstring("pwwkew"));   // Output: 3 ("wke")
    }
}