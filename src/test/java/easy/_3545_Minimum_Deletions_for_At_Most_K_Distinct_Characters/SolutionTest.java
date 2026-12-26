package easy._3545_Minimum_Deletions_for_At_Most_K_Distinct_Characters;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

public class SolutionTest {

    @ParameterizedTest
    @MethodSource("arguments")
    void testArguments(String s, int k, int expected) {
        int actual = new Solution().minDeletion(s, k);

        Assertions.assertEquals(expected, actual);
    }

    static Stream<Arguments> arguments() {

        return Stream.of(
                Arguments.of("abc", 2, 1),
                Arguments.of("aabb", 2, 0),
                Arguments.of("yyyzz", 1, 2)
        );
    }
}
