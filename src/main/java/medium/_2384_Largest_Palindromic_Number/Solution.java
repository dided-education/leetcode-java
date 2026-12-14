package medium._2384_Largest_Palindromic_Number;

import annotations.Medium;

@Medium
public class Solution {

    public String largestPalindromic(String num) {
        int[] freq = new int[10];

        for (var ch : num.toCharArray()) {
            freq[ch - '0']++;
        }

        String center = null;
        StringBuilder answer = new StringBuilder();

        for (int i = 9; i >= 0; --i) {
            if (freq[i] % 2 == 1 && center == null) {
                center = String.valueOf(i);
            }

            if (i == 0 && answer.isEmpty()) {
                if (center == null) {
                    return "0";
                } else {
                    return center;
                }
            }

            answer.repeat(String.valueOf(i), freq[i] / 2);

        }

        return answer + (center == null ? "" : center) + answer.reverse();
    }
}
