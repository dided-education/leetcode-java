package medium._2104_Sum_of_Subarray_Ranges;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

public class SolutionTest {

    @ParameterizedTest
    @MethodSource("arguments")
    void testArguments(int[] nums, long expected) {
        long actual = new Solution().subArrayRanges(nums);

        Assertions.assertEquals(expected, actual);
    }

    static Stream<Arguments> arguments() {

        return Stream.of(
                Arguments.of(new int[]{1, 2, 3}, 4L),
                Arguments.of(new int[]{1, 3, 3}, 4L),
                Arguments.of(new int[]{4, -2, -3, 4, 1}, 59L)
        );
    }
}
