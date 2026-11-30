package easy._3411_Maximum_Subarray_With_Equal_Products;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

public class SolutionTest {

    @ParameterizedTest
    @MethodSource("arguments")
    void testArguments(int[] nums, int expected) {
        int actual = new Solution().maxLength(nums);

        Assertions.assertEquals(expected, actual);
    }

    static Stream<Arguments> arguments() {

        return Stream.of(
                Arguments.of(new int[]{1, 2, 1, 2, 1, 1, 1}, 5),
                Arguments.of(new int[]{2, 3, 4, 5, 6}, 3),
                Arguments.of(new int[]{1, 2, 3, 1, 4, 5, 1}, 5)
        );
    }
}
