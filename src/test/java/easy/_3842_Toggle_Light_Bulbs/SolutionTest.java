package easy._3842_Toggle_Light_Bulbs;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

public class SolutionTest {

    @ParameterizedTest
    @MethodSource("arguments")
    void testArguments(List<Integer> bulbs, List<Integer> expected) {
        List<Integer> actual = new Solution().toggleLightBulbs(bulbs);

        Assertions.assertEquals(expected, actual);
    }

    static Stream<Arguments> arguments() {

        return Stream.of(
                Arguments.of(List.of(10,30,20,10), List.of(20, 30)),
                Arguments.of(List.of(100, 100), List.of())
        );
    }
}
