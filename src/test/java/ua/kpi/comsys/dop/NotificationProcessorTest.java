package ua.kpi.comsys.dop;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Locale;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/*
 * Очікувані рядки записані звичайними літералами з \n, а не Text Blocks:
 * так тест не повторює спосіб реалізації та явно показує кожен перенос.
 */
class NotificationProcessorTest {

    private final NotificationProcessor processor = new NotificationProcessor();

    @Test
    @DisplayName("TextMsg: тип, відправник і текст")
    void formatsTextMessage() {
        String result = processor.process(new TextMsg("Olena", "See you at 10:00"));

        assertEquals("Notification: TEXT\nFrom: Olena\nMessage: See you at 10:00", result);
    }

    @Test
    @DisplayName("ImageMsg: URL і розмір у дужках")
    void formatsImageMessage() {
        String result = processor.process(
                new ImageMsg("Taras", "https://example.com/cat.png", 245));

        assertEquals(
                "Notification: IMAGE\nFrom: Taras\nURL: https://example.com/cat.png (245 KB)",
                result);
    }

    @Test
    @DisplayName("AudioMsg: тривалість у секундах")
    void formatsAudioMessage() {
        String result = processor.process(new AudioMsg("Iryna", 37));

        assertEquals("Notification: AUDIO\nFrom: Iryna\nDuration: 37 seconds", result);
    }

    @Test
    @DisplayName("null: IllegalArgumentException із заданим повідомленням")
    void rejectsNull() {
        IllegalArgumentException error = assertThrows(
                IllegalArgumentException.class, () -> processor.process(null));

        assertEquals("Notification cannot be null", error.getMessage());
    }

    @Test
    @DisplayName("Символи % у даних користувача не вважаються форматом")
    void keepsPercentSignsFromUserData() {
        String result = processor.process(new TextMsg("100%", "%s %d %n"));

        assertEquals("Notification: TEXT\nFrom: 100%\nMessage: %s %d %n", result);
    }

    @Test
    @DisplayName("Багаторядковий текст і пробіли на краях зберігаються")
    void keepsMultilineText() {
        String result = processor.process(new TextMsg("Olena", "  first\nsecond  "));

        assertEquals("Notification: TEXT\nFrom: Olena\nMessage:   first\nsecond  ", result);
    }

    @Test
    @DisplayName("Цифри не залежать від локалі системи")
    void numbersDoNotDependOnDefaultLocale() {
        Locale original = Locale.getDefault();
        try {
            Locale.setDefault(Locale.forLanguageTag("ar-EG"));

            assertEquals(
                    "Notification: IMAGE\nFrom: Taras\nURL: a.png (1024 KB)",
                    processor.process(new ImageMsg("Taras", "a.png", 1024)));
            assertEquals(
                    "Notification: AUDIO\nFrom: Iryna\nDuration: 90 seconds",
                    processor.process(new AudioMsg("Iryna", 90)));
        } finally {
            Locale.setDefault(original);
        }
    }
}
