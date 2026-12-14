package medium._2384_Largest_Palindromic_Number;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

public class SolutionTest {

    @ParameterizedTest
    @MethodSource("arguments")
    void testArguments(String num, String expected) {
        String actual = new Solution().largestPalindromic(num);

        Assertions.assertEquals(expected, actual);
    }

    static Stream<Arguments> arguments() {

        return Stream.of(
                Arguments.of("444947137", "7449447"),
                Arguments.of("00009", "9"),
                Arguments.of("00001105", "1005001"),
                Arguments.of("0", "0")
        );
    }
}
