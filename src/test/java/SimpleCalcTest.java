import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class SimpleCalcTest {

    SimpleCalc easyCalc;

    @BeforeEach
    void setUp() {
        easyCalc = new SimpleCalc();
    }

    @DisplayName("Add method two pos nums")
    @Test
    void add_twoPos_shouldPass() {
        int sum = easyCalc.add(5, 6);
        assertEquals(11, sum);
    }

}