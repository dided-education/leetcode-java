package medium._3738_Longest_NonDecreasing_Subarray_After_Replacing_at_Most_One_Element;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

public class SolutionTest {

    @ParameterizedTest
    @MethodSource("arguments")
    void testArguments(int[] nums, int expected) {
        int actual = new Solution().longestSubarray(nums);

        Assertions.assertEquals(expected, actual);
    }

    static Stream<Arguments> arguments() {

        return Stream.of(
                Arguments.of(new int[]{1, 2, 3, 1, 2}, 4),
                Arguments.of(new int[]{2, 2, 2, 2, 2}, 5),
                Arguments.of(new int[]{2}, 1),
                Arguments.of(new int[]{3, -4, -2}, 3)
        );
    }
}
