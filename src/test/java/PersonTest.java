import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class PersonTest {

    private static Stream<Arguments> provideNames_fullNames() {
        return Stream.of(
                Arguments.of(new Person("Bill", null, "Dauterive"), false),
                Arguments.of(new Person("Phillip", "J", "Fry"), true),
                Arguments.of(new Person("Daphne", "Ann", "Blake"), true),
                Arguments.of(new Person("Quincy", "", "Magoo"), false),
                Arguments.of(new Person("Leopold", " ", "Stotch"), false)
        );
    }

    @DisplayName("test full name")
    @ParameterizedTest
    @MethodSource("provideNames_fullNames")
    void fullName_mix_shouldDisplayNameBoolean(Person p, boolean exp) {
        boolean hasFull = p.hasFullName();
        assertEquals(exp, hasFull);
    }

    private static Stream<Arguments> provideNames_fullDisplay() {
        return Stream.of(
                Arguments.of(new Person("Bill", null, "Dauterive"), "Bill Dauterive"),
                Arguments.of(new Person("Phillip", "J", "Fry"), "Phillip J Fry"),
                Arguments.of(new Person("Daphne", "Ann", "Blake"), "Daphne Ann Blake"),
                Arguments.of(new Person("Quincy", "", "Magoo"), "Quincy Magoo"),
                Arguments.of(new Person("Leopold", " ", "Stotch"), "Leopold Stotch")
        );
    }

    @DisplayName("test full name display")
    @ParameterizedTest
    @MethodSource("provideNames_fullDisplay")
    void fullName_mix_shouldDisplayName(Person p, String exp) {
        String name = p.fullName();
        assertEquals(exp, name);
    }

}