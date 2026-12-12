package medium._3732_Maximum_Product_of_Three_Elements_After_One_Replacement;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

public class SolutionTest {

    @ParameterizedTest
    @MethodSource("arguments")
    void testArguments(int[] nums, long expected) {
        long actual = new Solution().maxProduct(nums);

        Assertions.assertEquals(expected, actual);
    }

    static Stream<Arguments> arguments() {

        return Stream.of(
                Arguments.of(new int[]{-5, 7, 0}, 3500000L),
                Arguments.of(new int[]{-4, -2, -1, -3}, 1200000L),
                Arguments.of(new int[]{0, 10, 0}, 0L)
        );
    }
}
