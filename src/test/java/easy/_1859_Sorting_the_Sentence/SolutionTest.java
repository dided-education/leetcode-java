package easy._1859_Sorting_the_Sentence;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

public class SolutionTest {

    @ParameterizedTest
    @MethodSource("arguments")
    void testArguments(String s, String expected) {
        String actual = new Solution().sortSentence(s);

        Assertions.assertEquals(expected, actual);
    }

    static Stream<Arguments> arguments() {

        return Stream.of(
                Arguments.of("is2 sentence4 This1 a3", "This is a sentence"),
                Arguments.of("Myself2 Me1 I4 and3", "Me Myself and I")
        );
    }
}
