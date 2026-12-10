package medium._2295_Replace_Elements_in_an_Array;

import annotations.Medium;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

@Medium
public class Solution2 {

    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Set<Integer>> indexes = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            if (!indexes.containsKey(nums[i])) {
                indexes.put(nums[i], new HashSet<>());
            }
            indexes.get(nums[i]).add(i);
        }

        for (int[] operation : operations) {
            int oldValue = operation[0];
            int newValue = operation[1];

            if (!indexes.containsKey(newValue)) {
                indexes.put(newValue, new HashSet<>());
            }

            indexes.get(newValue).addAll(indexes.get(oldValue));
            indexes.remove(oldValue);
        }

        for (var valueIndexes: indexes.entrySet()) {
            int value = valueIndexes.getKey();
            for (var index: valueIndexes.getValue()) {
                nums[index] = value;
            }
        }

        return nums;
    }
}
