package medium._3738_Longest_NonDecreasing_Subarray_After_Replacing_at_Most_One_Element;

import annotations.Medium;

import java.util.Arrays;

@Medium
public class Solution3 {

    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 1) {
            return n;
        }

        int[] prefix = new int[n];
        int[] suffix = new int[n];

        int currentLength = 1;
        prefix[0] = 1;
        for (int i = 1; i < n; ++i) {
            if (nums[i - 1] > nums[i]) {
                currentLength = 1;
            } else {
                currentLength++;
            }
            prefix[i] = currentLength;
        }

        currentLength = 1;
        suffix[n - 1] = 1;
        for (int i = n - 2; i >= 0; --i) {
            if (nums[i] > nums[i + 1]) {
                currentLength = 1;
            } else {
                currentLength++;
            }
            suffix[i] = currentLength;
        }

        System.out.println(Arrays.toString(prefix));
        System.out.println(Arrays.toString(suffix));
        int maxLength = Math.max(Math.max(suffix[0], suffix[1] + 1), Math.max(prefix[n - 1], prefix[n - 2] + 1));

        for (int i = 1; i < n - 1; ++i) {
            maxLength = Math.max(maxLength, Math.max(prefix[i], suffix[i]));
            if (nums[i - 1] > nums[i]) {
                if (nums[i - 1] <= nums[i + 1]) {
                    maxLength = Math.max(maxLength, prefix[i - 1] + suffix[i + 1] + 1);
                } else {
                    maxLength = Math.max(maxLength, Math.max(prefix[i - 1] + 1, suffix[i + 1] + 1));
                }
            }
        }
        return maxLength;
    }
}
