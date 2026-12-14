package easy._0409_Longest_Palindrome;

import annotations.Easy;

import java.util.HashMap;
import java.util.Map;

@Easy
public class Solution2 {

    public int longestPalindrome(String s) {
        Map<Character, Integer> freq = new HashMap<>();

        for (char ch: s.toCharArray()) {
            if (!freq.containsKey(ch)) {
                freq.put(ch, 0);
            }
            freq.put(ch, freq.get(ch) + 1);
        }

        int maxSize = 0;
        boolean hasOdd = false;
        for (var size: freq.values()) {
            if (size % 2 == 1) {
                hasOdd = true;
            }

            maxSize += (size / 2) * 2;
        }

        return maxSize + (hasOdd ? 1 : 0);
    }
}
