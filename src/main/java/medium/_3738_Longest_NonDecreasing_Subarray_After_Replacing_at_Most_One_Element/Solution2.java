package medium._3738_Longest_NonDecreasing_Subarray_After_Replacing_at_Most_One_Element;

import annotations.Medium;

@Medium
public class Solution2 {

    public int longestSubarray(int[] nums) {
        if (nums.length <= 1) {
            return nums.length;
        }
        int lastReplaceElementIndex = -1;
        int lastReplaceElementValue = -1;

        if (nums[0] > nums[1]) {
            lastReplaceElementIndex = 0;
            lastReplaceElementValue = nums[0];
            nums[0] = nums[1];
        }

            int left = 0;
        int maxLength = 0;

        for (int i = 1; i < nums.length; ++i) {
            if (nums[i - 1] > nums[i]) {
                if (lastReplaceElementIndex != -1) {
                    nums[lastReplaceElementIndex] = lastReplaceElementValue;
                }
                left = lastReplaceElementIndex + 1;
                lastReplaceElementIndex = i;
                lastReplaceElementValue = nums[i];
                nums[i] = nums[i - 1];
            }

            //System.out.println(Arrays.toString(nums));
            //System.out.println("left = " + left + " | lastReplaceElementIndex = " + lastReplaceElementIndex);

            maxLength = Math.max(maxLength, i - left + 1);
        }

        return maxLength;
    }
}
