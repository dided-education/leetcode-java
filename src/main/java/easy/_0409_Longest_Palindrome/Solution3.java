package easy._0409_Longest_Palindrome;

import annotations.Easy;

import java.util.HashMap;
import java.util.Map;

@Easy
public class Solution3 {

    public int longestPalindrome(String s) {
        Map<Character, Counter> freq = new HashMap<>();

        for (char ch : s.toCharArray()) {
            if (!freq.containsKey(ch)) {
                freq.put(ch, new Counter());
            }
            freq.get(ch).value++;
        }

        int maxSize = 0;
        boolean hasOdd = false;
        for (var size : freq.values()) {
            if (size.value % 2 == 1) {
                hasOdd = true;
            }

            maxSize += (size.value / 2) * 2;
        }

        return maxSize + (hasOdd ? 1 : 0);
    }
}

class Counter {
    int value = 0;
}