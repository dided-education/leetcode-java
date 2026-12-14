package medium._0029_Divide_Two_Integers;

import annotations.Medium;

@Medium
class Solution2 {
    public int divide(int dividend, int divisor) {
        if (dividend == divisor) return 1;

        boolean sign = true;

        if (dividend < 0 && divisor > 0) sign = false;
        if (dividend > 0 && divisor < 0) sign = false;

        dividend = dividend >= 0 ? dividend : -dividend;
        divisor = divisor >= 0 ? divisor : -divisor;

        long answer = 0;
        int sum = 0;

        while (sum <= dividend) {
            answer++;
            sum += divisor;
        }

        answer -= 1;
        

        long result = sign ? answer : -answer;

        if (result > Integer.MAX_VALUE) return Integer.MAX_VALUE;
        if (result < Integer.MIN_VALUE) return Integer.MIN_VALUE;

        return (int) result;
    }
}