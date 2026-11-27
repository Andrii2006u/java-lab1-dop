# Лабораторна робота №1: Data-Oriented Programming у Java

[![tests](https://github.com/Andrii2006u/java-lab1-dop/actions/workflows/ci.yml/badge.svg)](https://github.com/Andrii2006u/java-lab1-dop/actions/workflows/ci.yml)

Дисципліна «Технології розробки на платформі Java».
Виконав: Сергіюк Андрій Юрійович, група ІА-42.

## Опис проєкту

Модель сповіщень трьох видів і сервіс, який перетворює сповіщення на текст.
Дані та алгоритм розділені:

| Тип | Роль |
|---|---|
| `Notification` | `sealed interface`, закритий перелік видів сповіщень |
| `TextMsg(sender, text)` | текстове повідомлення |
| `ImageMsg(sender, url, sizeKb)` | зображення |
| `AudioMsg(sender, durationSeconds)` | голосове повідомлення |
| `NotificationProcessor` | `process()`: `switch` із record patterns і Text Blocks |

Усі класи лежать у пакеті `ua.kpi.comsys.dop`. Records незмінні й перевіряють
дані в компактних конструкторах: `null` або порожній рядок і число, не більше
за нуль, спричиняють `IllegalArgumentException`.

## Розрахунок варіанта

`V = N mod 3`. Використано порядковий номер у списку групи: `N = 5`.

`V = 5 mod 3 = 2`, тобто варіант 2 (`Notification`).

## Приклад

```java
var processor = new NotificationProcessor();
System.out.println(processor.process(
        new ImageMsg("Taras", "https://example.com/cat.png", 245)));
```

```text
Notification: IMAGE
From: Taras
URL: https://example.com/cat.png (245 KB)
```

Рядок, який повертає `process()`, не має перенесення в кінці.
У шаблоні `TextMsg` із завдання після `Message:` пропущено позначку `_`;
на це місце підставляється `text`.

## Запуск тестів

Потрібен JDK 21 або новіший (`switch` із патернами став сталою частиною мови
в Java 21). Maven окремо встановлювати не треба.

```bash
git clone https://github.com/Andrii2006u/java-lab1-dop.git
cd java-lab1-dop
./mvnw test
```

У Windows замість `./mvnw` запускайте `mvnw.cmd`.

Тести разом із перевіркою покриття:

```bash
./mvnw verify
```

Звіт JaCoCo з'явиться у `target/site/jacoco/index.html`. Збірка завершиться
помилкою, якщо `NotificationProcessor` покритий не на 100% рядків і гілок.

Якщо Maven бере старий JDK, вкажіть потрібний (macOS):

```bash
JAVA_HOME=$(/usr/libexec/java_home -v 21) ./mvnw test
```
