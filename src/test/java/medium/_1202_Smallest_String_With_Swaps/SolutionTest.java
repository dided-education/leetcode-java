package medium._1202_Smallest_String_With_Swaps;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

public class SolutionTest {

    @ParameterizedTest
    @MethodSource("arguments")
    void testArguments(String s, List<List<Integer>> pairs, String expected) {
        String actual = new Solution().smallestStringWithSwaps(s, pairs);

        Assertions.assertEquals(expected, actual);
    }

    static Stream<Arguments> arguments() {

        return Stream.of(
                Arguments.of("dcab",
                        List.of(List.of(0, 3), List.of(1, 2)),
                        "bacd"),
                Arguments.of("dcab",
                        List.of(List.of(0, 3), List.of(1, 2), List.of(0, 2)),
                        "abcd"),
                Arguments.of("cba",
                        List.of(List.of(0, 1), List.of(1, 2)),
                        "abc"),
                Arguments.of("dcab", List.of(),
                        "dcab"),
                Arguments.of("zbxxxdgmbz",
                        List.of(List.of(1, 0), List.of(7, 1), List.of(9, 1), List.of(3, 0), List.of(7, 1), List.of(0, 4), List.of(6, 5), List.of(2, 6), List.of(6, 4), List.of(6, 0)),
                        "bdgmxxxzbz")
        );
    }
}
