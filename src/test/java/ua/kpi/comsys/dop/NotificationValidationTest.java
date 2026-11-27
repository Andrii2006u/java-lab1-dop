package ua.kpi.comsys.dop;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.stream.Stream;
import org.junit.jupiter.api.Named;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

class NotificationValidationTest {

    /** Кожне текстове поле кожного record: решта аргументів коректні. */
    static Stream<Named<Function<String, Notification>>> textFields() {
        return Stream.of(
                Named.of("TextMsg.sender", value -> new TextMsg(value, "text")),
                Named.of("TextMsg.text", value -> new TextMsg("sender", value)),
                Named.of("ImageMsg.sender", value -> new ImageMsg(value, "url", 1)),
                Named.of("ImageMsg.url", value -> new ImageMsg("sender", value, 1)),
                Named.of("AudioMsg.sender", value -> new AudioMsg(value, 1)));
    }

    /** Кожне поле кожного record у поєднанні з кожним недопустимим рядком. */
    static Stream<Arguments> invalidText() {
        String[] invalid = {null, "", " ", "   ", "\t", "\n", " \r\n "};
        return textFields().flatMap(
                field -> Stream.of(invalid).map(value -> Arguments.of(field, value)));
    }

    static Stream<Named<IntFunction<Notification>>> numberFields() {
        return Stream.of(
                Named.of("ImageMsg.sizeKb", value -> new ImageMsg("sender", "url", value)),
                Named.of("AudioMsg.durationSeconds", value -> new AudioMsg("sender", value)));
    }

    static Stream<Arguments> nonPositiveNumbers() {
        return numberFields().flatMap(
                field -> Stream.of(0, -1, Integer.MIN_VALUE)
                        .map(value -> Arguments.of(field, value)));
    }

    static Stream<Arguments> positiveNumbers() {
        return numberFields().flatMap(
                field -> Stream.of(1, Integer.MAX_VALUE)
                        .map(value -> Arguments.of(field, value)));
    }

    @ParameterizedTest(name = "{0} = [{1}]")
    @MethodSource("invalidText")
    void rejectsNullOrBlankText(Function<String, Notification> create, String value) {
        assertThrows(IllegalArgumentException.class, () -> create.apply(value));
    }

    @ParameterizedTest(name = "{0} = {1}")
    @MethodSource("nonPositiveNumbers")
    void rejectsNonPositiveNumber(IntFunction<Notification> create, int value) {
        assertThrows(IllegalArgumentException.class, () -> create.apply(value));
    }

    @ParameterizedTest(name = "{0} = {1}")
    @MethodSource("positiveNumbers")
    void acceptsPositiveNumber(IntFunction<Notification> create, int value) {
        assertDoesNotThrow(() -> create.apply(value));
    }

    @ParameterizedTest
    @ValueSource(strings = {"a", " a ", "Олена"})
    void acceptsTextWithVisibleCharacters(String value) {
        assertEquals(value, new TextMsg(value, value).sender());
    }

    @Test
    void errorMessageNamesTheInvalidField() {
        IllegalArgumentException error = assertThrows(
                IllegalArgumentException.class, () -> new ImageMsg("sender", "url", -5));

        assertEquals("sizeKb must be positive, got -5", error.getMessage());
    }

    @Test
    void recordsWithSameDataAreEqual() {
        assertEquals(new AudioMsg("Iryna", 37), new AudioMsg("Iryna", 37));
    }
}
