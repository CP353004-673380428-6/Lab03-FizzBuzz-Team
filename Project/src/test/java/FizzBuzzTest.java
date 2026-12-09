import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class FizzBuzzTest {
    @ParameterizedTest
    @ValueSource(ints = {1, 2, 4, 7, 98})
    void returnsNumberWhenNotMultipleOfThreeOrFive(int number) {
        assertEquals(String.valueOf(number), FizzBuzz.format(number));
    }

    @ParameterizedTest
    @ValueSource(ints = {3, 6, 9, 99})
    void returnsFizzForMultiplesOfThreeOnly(int number) {
        assertEquals("Fizz", FizzBuzz.format(number));
    }

    @ParameterizedTest
    @ValueSource(ints = {5, 10, 20, 100})
    void returnsBuzzForMultiplesOfFiveOnly(int number) {
        assertEquals("Buzz", FizzBuzz.format(number));
    }

    @ParameterizedTest
    @ValueSource(ints = {15, 30, 45, 90})
    void returnsFizzBuzzForMultiplesOfThreeAndFive(int number) {
        assertEquals("FizzBuzz", FizzBuzz.format(number));
    }

    @Test
    void mainPrintsOneHundredLinesWithExpectedEntries() {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream captured = new ByteArrayOutputStream();
        try {
            System.setOut(new PrintStream(captured));
            FizzBuzz.main(new String[0]);
        } finally {
            System.setOut(originalOut);
        }

        String[] lines = captured.toString().trim().split("\\R");
        assertEquals(100, lines.length);
        assertEquals("1", lines[0]);
        assertEquals("Fizz", lines[2]);
        assertEquals("Buzz", lines[4]);
        assertEquals("FizzBuzz", lines[14]);
        assertEquals("Buzz", lines[99]);
    }
}
