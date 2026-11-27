package ua.kpi.comsys.dop;

/**
 * Текстове повідомлення.
 *
 * @param sender відправник, не порожній
 * @param text   текст повідомлення, не порожній
 */
public record TextMsg(String sender, String text) implements Notification {

    public TextMsg {
        Checks.requireText(sender, "sender");
        Checks.requireText(text, "text");
    }
}
