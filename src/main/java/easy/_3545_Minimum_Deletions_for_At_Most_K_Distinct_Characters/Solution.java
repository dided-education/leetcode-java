package easy._3545_Minimum_Deletions_for_At_Most_K_Distinct_Characters;

import annotations.Easy;

import java.util.Arrays;

@Easy
public class Solution {

    public int minDeletion(String s, int k) {
        if (s.length() <= k) {
            return 0;
        }

        int[] freq = new int[26];
        int unique = 0;

        for (char ch: s.toCharArray()) {
            freq[ch - 'a']++;
            if (freq[ch - 'a'] == 1) {
                unique++;
            }
        }
        Arrays.sort(freq);
        int i = 0;
        while (i < 26) {
            if (freq[i] > 0) {
                break;
            }
            i++;
        }

        int answer = 0;
        while (unique > k) {
            answer += freq[i];
            i++;
            unique--;
        }

        return answer;
    }
}
