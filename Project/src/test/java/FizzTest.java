import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class FizzTest {
    @ParameterizedTest
    @ValueSource(ints = {3, 6, 15})
    void recognizesMultiplesOfThree(int number) {
        assertTrue(Fizz.isMultipleOf3(number));
    }

    @Test
    void rejectsSeven() {
        assertFalse(Fizz.isMultipleOf3(7));
    }
}
