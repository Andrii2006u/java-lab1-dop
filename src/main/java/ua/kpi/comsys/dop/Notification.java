package ua.kpi.comsys.dop;

/**
 * Сповіщення. Набір видів закритий: компілятор знає всі реалізації
 * і перевіряє, що switch у {@link NotificationProcessor} розглядає кожну.
 */
public sealed interface Notification permits TextMsg, ImageMsg, AudioMsg {
}
