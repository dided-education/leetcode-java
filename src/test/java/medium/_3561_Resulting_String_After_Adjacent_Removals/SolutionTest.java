package medium._3561_Resulting_String_After_Adjacent_Removals;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

public class SolutionTest {

    @ParameterizedTest
    @MethodSource("arguments")
    void testArguments(String s, String expected) {
        String actual = new Solution().resultingString(s);

        Assertions.assertEquals(expected, actual);
    }

    static Stream<Arguments> arguments() {

        return Stream.of(
                Arguments.of("abc", "c"),
                Arguments.of("adcb", ""),
                Arguments.of("zadb", "db")
        );
    }
}
