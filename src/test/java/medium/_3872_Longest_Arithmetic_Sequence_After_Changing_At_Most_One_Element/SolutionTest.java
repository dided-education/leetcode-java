package medium._3872_Longest_Arithmetic_Sequence_After_Changing_At_Most_One_Element;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

public class SolutionTest {

    @ParameterizedTest
    @MethodSource("arguments")
    void testArguments(int[] nums, int expected) {
        int actual = new Solution().longestArithmetic(nums);

        Assertions.assertEquals(expected, actual);
    }

    static Stream<Arguments> arguments() {

        return Stream.of(
                Arguments.of(new int[]{9, 7, 5, 10, 1}, 5),
                Arguments.of(new int[]{1, 2, 6, 7}, 3),
                Arguments.of(new int[]{1, 1, 1, 2}, 4),
                Arguments.of(new int[]{1, 1, 1, 1}, 4),
                Arguments.of(new int[]{1, 1, 3, 4}, 4),
                Arguments.of(new int[]{79734, 13414, 52866, 11223, 46264, 42963}, 4),
                Arguments.of(new int[]{95219, 97921, 12842, 55588, 98334}, 4),
                Arguments.of(new int[]{73585, 67932, 78366, 13587, 50973, 82383, 39667, 34014, 28361, 22708}, 6)
        );
    }
}
