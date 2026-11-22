package medium._3331_Find_Subtree_Sizes_After_Changes;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

public class SolutionTest {

    @ParameterizedTest
    @MethodSource("arguments")
    void testArguments(int[] parent, String s, int[] expected) {
        int[] actual = new Solution().findSubtreeSizes(parent, s);

        Assertions.assertArrayEquals(expected, actual);
    }

    static Stream<Arguments> arguments() {

        return Stream.of(
                Arguments.of(new int[]{-1, 0, 0, 1, 1, 1}, "abaabc", new int[]{6, 3, 1, 1, 1, 1}),
                Arguments.of(new int[]{-1, 0, 4, 0, 1}, "abbba", new int[]{5, 2, 1, 1, 1})
        );
    }
}
