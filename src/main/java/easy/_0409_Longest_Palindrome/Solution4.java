package easy._0409_Longest_Palindrome;

import annotations.Easy;

@Easy
public class Solution4 {

    public int longestPalindrome(String s) {
        int[] freq = new int[26 + 26];

        for (char ch: s.toCharArray()) {
            if (ch >= 'A' && ch <= 'Z') {
                freq[26 + ch - 'A']++;
            } else {
                freq[ch - 'a']++;
            }
        }

        int maxSize = 0;
        boolean hasOdd = false;

        for (var size: freq) {
            if (size % 2 == 1) {
                hasOdd = true;
            }

            maxSize += (size / 2) * 2;
        }

        return maxSize + (hasOdd ? 1 : 0);
    }
}