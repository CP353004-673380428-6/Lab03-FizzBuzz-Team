import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class BuzzTest {
    @ParameterizedTest
    @ValueSource(ints = {5, 10, 15})
    void recognizesMultiplesOfFive(int number) {
        assertTrue(Buzz.isMultipleOf5(number));
    }

    @Test
    void rejectsSeven() {
        assertFalse(Buzz.isMultipleOf5(7));
    }
}