package medium._1254_Number_of_Closed_Islands;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

public class SolutionTest {

    @ParameterizedTest
    @MethodSource("arguments")
    void testArguments(int[][] grid, int expected) {
        int actual = new Solution().closedIsland(grid);

        Assertions.assertEquals(expected, actual);
    }

    static Stream<Arguments> arguments() {
        return Stream.of(
                Arguments.of(new int[][]{
                                {1, 1, 1, 1, 1, 1, 1, 0},
                                {1, 0, 0, 0, 0, 1, 1, 0},
                                {1, 0, 1, 0, 1, 1, 1, 0},
                                {1, 0, 0, 0, 0, 1, 0, 1},
                                {1, 1, 1, 1, 1, 1, 1, 0}},
                        2),
                Arguments.of(new int[][]{
                                {0, 0, 1, 0, 0},
                                {0, 1, 0, 1, 0},
                                {0, 1, 1, 1, 0}},
                        1),
                Arguments.of(new int[][]{
                                {0, 0, 1, 1, 0, 1, 0, 0, 1, 0},
                                {1, 1, 0, 1, 1, 0, 1, 1, 1, 0},
                                {1, 0, 1, 1, 1, 0, 0, 1, 1, 0},
                                {0, 1, 1, 0, 0, 0, 0, 1, 0, 1},
                                {0, 0, 0, 0, 0, 0, 1, 1, 1, 0},
                                {0, 1, 0, 1, 0, 1, 0, 1, 1, 1},
                                {1, 0, 1, 0, 1, 1, 0, 0, 0, 1},
                                {1, 1, 1, 1, 1, 1, 0, 0, 0, 0},
                                {1, 1, 1, 0, 0, 1, 0, 1, 0, 1},
                                {1, 1, 1, 0, 1, 1, 0, 1, 1, 0}},
                        5)
        );
    }
}