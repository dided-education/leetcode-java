package medium._1992_Find_All_Groups_of_Farmland;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import utils.Utils;

import java.util.stream.Stream;

public class SolutionTest {

    @ParameterizedTest
    @MethodSource("arguments")
    void testArguments(int[][] land, int[][] expected) {
        int[][] actual = new Solution().findFarmland(land);

        Assertions.assertArrayEquals(expected, actual, Utils.assertionArraysMessage(expected, actual));
    }

    static Stream<Arguments> arguments() {

        return Stream.of(
                Arguments.of(new int[][]{{1, 0, 0}, {0, 1, 1}, {0, 1, 1}}, new int[][]{{0, 0, 0, 0}, {1, 1, 2, 2}}),
                Arguments.of(new int[][]{{1, 1}, {1, 1}}, new int[][]{{0, 0, 1, 1}}),
                Arguments.of(new int[][]{{0}}, new int[][]{})
        );
    }
}
