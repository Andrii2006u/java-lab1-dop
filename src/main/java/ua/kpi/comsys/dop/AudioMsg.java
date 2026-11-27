package ua.kpi.comsys.dop;

/**
 * Голосове повідомлення.
 *
 * @param sender          відправник, не порожній
 * @param durationSeconds тривалість у секундах, більша за нуль
 */
public record AudioMsg(String sender, int durationSeconds) implements Notification {

    public AudioMsg {
        Checks.requireText(sender, "sender");
        Checks.requirePositive(durationSeconds, "durationSeconds");
    }
}
