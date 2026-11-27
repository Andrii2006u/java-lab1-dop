package ua.kpi.comsys.dop;

/** Перетворює сповіщення на текст. Дані лежать у records, алгоритм тут. */
public class NotificationProcessor {

    /**
     * Форматує сповіщення за шаблоном його виду.
     *
     * @param notification сповіщення
     * @return кілька рядків, розділених {@code \n}, без перенесення в кінці
     * @throws IllegalArgumentException якщо {@code notification == null}
     */
    public String process(Notification notification) {
        // Без default: новий вид сповіщення зупинить компіляцію саме тут.
        // Числа підставляються через %s, тому локаль не змінює цифри.
        return switch (notification) {
            case null -> throw new IllegalArgumentException("Notification cannot be null");
            case TextMsg(var sender, var text) -> """
                    Notification: TEXT
                    From: %s
                    Message: %s""".formatted(sender, text);
            case ImageMsg(var sender, var url, var sizeKb) -> """
                    Notification: IMAGE
                    From: %s
                    URL: %s (%s KB)""".formatted(sender, url, sizeKb);
            case AudioMsg(var sender, var durationSeconds) -> """
                    Notification: AUDIO
                    From: %s
                    Duration: %s seconds""".formatted(sender, durationSeconds);
        };
    }
}
