# Практика №7 — Пакеты и исключения

Продолжение калькулятора площадей из практики №6. Меню, ввод, вычисления, сравнение и сортировка фигур, история и ее сортировка сохранены.

Корневой пакет `ru.urfu.student.figures`: `app` отвечает за запуск и консольный интерфейс, `model` — за фигуры, перечисление и запись, `service` — за расчеты, сортировку и историю, `exception` — за собственные исключения.

## Структура проекта

```text
practice-07/
├── README.md
└── src/
    └── ru/
        └── urfu/
            └── student/
                └── figures/
                    ├── app/
                    ├── exception/
                    ├── model/
                    └── service/
```

Корень исходников — `src`. GitHub может показывать последовательность вложенных папок одной строкой `src/ru/urfu/student/figures`; это отдельные каталоги, а не одна папка.

В IntelliJ IDEA откройте `practice-07`, выберите JDK 17 или новее и отметьте папку `src` как Sources Root (Mark Directory as → Sources Root). Запускайте класс `ru.urfu.student.figures.app.Main`.

## Запуск (JDK 17 или новее)

Из папки `practice-07`:

```bash
javac -encoding UTF-8 -d out -sourcepath src src/ru/urfu/student/figures/app/Main.java
java -cp out ru.urfu.student.figures.app.Main
```

## Проверка

Вводите значения по одному на строку. Нормальный запуск: `1, 3, 1, 3, 4, 2, 2, 1, 5, 2, 5, 4`. Площади после сортировки и в истории: 10, 12, 12.566370614359172.

| Ситуация | Исключение и обработка | Пример ввода |
|---|---|---|
| Количество не является целым числом | `NumberFormatException` в `ConsoleInput.readCount()` | `1, abc, 0` |
| Количество вне диапазона | `IllegalArgumentException` в `ConsoleInput.readCount()` | `1, -2, 0` |
| Вместо размера введено слово | `InputMismatchException` в `ConsoleInput.readPositive()` | `1, 1, 2, abc, 0` |
| История пуста | `EmptyHistoryException extends Exception` в `CalculationHistory.sortedResults()`, обрабатывается в `ConsoleMenu.printHistory()` | `5, 4` |
| Площадь выходит за диапазон положительных конечных double | `InvalidAreaException extends RuntimeException` в конструкторах фигур, обрабатывается в `ConsoleInput.readFigure()` | `1, 1, 2, 1e308, 0` |

После ошибки ввода пользователь может повторить ввод. После обращения к пустой истории программа возвращается в меню. Исключения имеют понятные сообщения. При отмене незавершенный набор фигур не добавляется в историю.
