package ua.kpi.comsys.dop;

/**
 * Повідомлення із зображенням.
 *
 * @param sender відправник, не порожній
 * @param url    адреса зображення, не порожня
 * @param sizeKb розмір файлу в кілобайтах, більший за нуль
 */
public record ImageMsg(String sender, String url, int sizeKb) implements Notification {

    public ImageMsg {
        Checks.requireText(sender, "sender");
        Checks.requireText(url, "url");
        Checks.requirePositive(sizeKb, "sizeKb");
    }
}
