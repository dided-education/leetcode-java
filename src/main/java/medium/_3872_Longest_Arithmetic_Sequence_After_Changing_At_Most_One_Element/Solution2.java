package medium._3872_Longest_Arithmetic_Sequence_After_Changing_At_Most_One_Element;

import annotations.Medium;

@Medium
public class Solution2 {

    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 3) return n;

        int[] prefix = new int[n];
        prefix[0] = 1;
        prefix[1] = 2;
        for (int i = 2; i < n; ++i) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                prefix[i] = prefix[i - 1] + 1;
            } else {
                prefix[i] = 2;
            }
        }

        int[] suffix = new int[n];
        suffix[n - 1] = 1;
        suffix[n - 2] = 2;
        for (int i = n - 3; i >= 0; --i) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                suffix[i] = suffix[i + 1] + 1;
            } else {
                suffix[i] = 2;
            }
        }

        int answer = Math.max(suffix[0], prefix[n - 1]);
        answer = Math.max(answer, Math.max(suffix[1], prefix[n - 2]));
        answer = Math.max(answer, suffix[1] + 1);
        answer = Math.max(answer, prefix[n - 2] + 1);

        if ((nums[3] - nums[2]) * 2 == nums[2] - nums[0]) {
            answer = Math.max(answer, prefix[0] + suffix[2] + 1);
        }

        if ((nums[n - 1] - nums[n - 2]) * 2 == nums[n - 2] - nums[n - 4]) {
            answer = Math.max(answer, prefix[n - 3] + suffix[n - 1] + 1);
        }

        for (int i = 2; i < n - 1; ++i) {
            answer = Math.max(answer, Math.max(prefix[i], suffix[i]));
            answer = Math.max(answer, prefix[i] + 1);
            answer = Math.max(answer, prefix[i - 1] + 1);
            answer = Math.max(answer, suffix[i] + 1);
            answer = Math.max(answer, suffix[i + 1] + 1);

            int d = nums[i - 1] - nums[i - 2];
            int d2 = nums[i + 1] - nums[i - 1];

            if (d2 == 2 * d && (i + 2 >= n || nums[i + 2] - nums[i + 1] == d)) {
                answer = Math.max(answer, prefix[i - 1] + suffix[i + 1] + 1);
            }
        }

        return answer;
    }
}
