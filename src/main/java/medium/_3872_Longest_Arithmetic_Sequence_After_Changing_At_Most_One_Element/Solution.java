package medium._3872_Longest_Arithmetic_Sequence_After_Changing_At_Most_One_Element;

import annotations.Medium;

@Medium
public class Solution {

    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 3) return n;

        int[] prefix = new int[n];
        prefix[0] = 1;
        prefix[1] = 2;
        for (int i = 2; i < n; ++i) {
            if ((long) nums[i] - nums[i - 1] == (long) nums[i - 1] - nums[i - 2]) {
                prefix[i] = prefix[i - 1] + 1;
            } else {
                prefix[i] = 2;
            }
        }

        int[] suffix = new int[n];
        suffix[n - 1] = 1;
        suffix[n - 2] = 2;
        for (int i = n - 3; i >= 0; --i) {
            if ((long) nums[i + 1] - nums[i] == (long) nums[i + 2] - nums[i + 1]) {
                suffix[i] = suffix[i + 1] + 1;
            } else {
                suffix[i] = 2;
            }
        }

        int answer = 3;
        for (int i = 0; i < n; ++i) {
            if (i > 0) answer = Math.max(answer, prefix[i - 1] + 1);
            if (i < n - 1) answer = Math.max(answer, suffix[i + 1] + 1);
        }

        for (int i = 1; i < n - 1; ++i) {
            long d2 = (long) nums[i + 1] - nums[i - 1];
            if (d2 % 2 != 0) continue;
            long d = d2 / 2;

            int left = 1;
            if (i >= 2 && (long) nums[i - 1] - nums[i - 2] == d) {
                left = prefix[i - 1];
            }
            int right = 1;
            if (i + 2 < n && (long) nums[i + 2] - nums[i + 1] == d) {
                right = suffix[i + 1];
            }
            answer = Math.max(answer, left + 1 + right);
        }

        return answer;
    }
}
