package medium._3732_Maximum_Product_of_Three_Elements_After_One_Replacement;

import annotations.Medium;

@Medium
public class Solution {

    public long maxProduct(int[] nums) {
        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;

        for (int num: nums) {
            if (num < 0) {
                num *= -1;
            }

            if (num >= max1) {
                max2 = max1;
                max1 = num;
            } else if (num >= max2) {
                max2 = num;
            }
        }

        return (long) max1 * max2 * 100_000;
    }
}
