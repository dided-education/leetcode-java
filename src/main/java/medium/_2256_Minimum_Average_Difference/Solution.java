package medium._2256_Minimum_Average_Difference;

import annotations.Medium;

@Medium
public class Solution {

    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] prefixSum = new long[n];
        prefixSum[0] = nums[0];
        for (int i = 1; i < n; ++i) {
            prefixSum[i] = prefixSum[i - 1] + nums[i];
        }
        long sum = prefixSum[n - 1];

        long minDifference = Integer.MAX_VALUE;
        int minIndex = 0;
        for (int i = 0; i < n; ++i) {
            long currentDifference = prefixSum[i] / (i + 1);
            if (i != n - 1) {
                currentDifference -= (sum - prefixSum[i]) / (n - 1 - i);
            }

            currentDifference = Math.abs(currentDifference);

            if (currentDifference < minDifference) {
                minDifference = currentDifference;
                minIndex = i;
            }
        }

        return minIndex;
    }
}
