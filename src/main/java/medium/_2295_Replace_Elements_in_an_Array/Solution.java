package medium._2295_Replace_Elements_in_an_Array;

import annotations.Medium;

@Medium
public class Solution {

    public int[] arrayChange(int[] nums, int[][] operations) {
        int[] replace = new int[1_000_001];
        for (int i = 0; i < nums.length; i++) {
            replace[nums[i]] = i;
        }

        for (var operation : operations) {
            int oldValue = operation[0];
            int newValue = operation[1];

            int index = replace[oldValue];
            nums[index] = newValue;
            replace[newValue] = index;
        }

        return nums;
    }
}
