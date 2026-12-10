package medium._2295_Replace_Elements_in_an_Array;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

public class SolutionTest {

    @ParameterizedTest
    @MethodSource("arguments")
    void testArguments(int[] nums, int[][] operations, int[] expected) {
        int[] actual = new Solution().arrayChange(nums, operations);

        Assertions.assertArrayEquals(expected, actual);
    }

    static Stream<Arguments> arguments() {

        return Stream.of(
                Arguments.of(new int[]{1, 2, 4, 6}, new int[][]{{1, 3}, {4, 7}, {6, 1}}, new int[]{3, 2, 7, 1}),
                Arguments.of(new int[]{1, 2}, new int[][]{{1, 3}, {2, 1}, {3, 2}}, new int[]{2, 1})
        );
    }
}
