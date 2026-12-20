package ru.urfu.student.figures.app;

import ru.urfu.student.figures.model.Circle;
import ru.urfu.student.figures.model.Figure;
import ru.urfu.student.figures.model.FigureType;
import ru.urfu.student.figures.model.Rectangle;

import java.math.BigDecimal;
import java.util.Scanner;

// чтение и проверка ввода, создание фигур выбранного типа
public class ConsoleInput {
    private final Scanner scanner;
    // флаг EOF для различения конца ввода и отмены размера
    private boolean inputEnded;

    // передача общего Scanner для консольного ввода
    public ConsoleInput(Scanner scanner) {
        this.scanner = scanner;
    }

    // чтение строки, null и установка флага при конце ввода
    public String readChoice() {
        if (!scanner.hasNextLine()) {
            inputEnded = true;
            return null;
        }
        return scanner.nextLine().trim();
    }

    // проверка окончания потока ввода отдельно от отмены
    public boolean isInputEnded() {
        return inputEnded;
    }

    // вывод форм участков и команды завершения
    public void printFigureMenu() {
        // массив допустимых форм из перечисления
        FigureType[] types = FigureType.values();
        for (int i = 0; i < types.length; i++) {
            System.out.println((i + 1) + ". " + types[i].getName());
        }
        System.out.println("0. Завершить расчет");
        System.out.print("Выберите форму участка: ");
    }

    // преобразование номера пункта меню в значение enum
    private FigureType figureType(String choice) {
        FigureType[] types = FigureType.values();
        for (int i = 0; i < types.length; i++) {
            if (Integer.toString(i + 1).equals(choice)) {
                return types[i];
            }
        }
        throw new IllegalArgumentException("Неизвестная форма участка.");
    }

    // чтение размеров и создание фигуры, null при отмене или конце ввода
    public Figure readFigure(String choice) {
        FigureType type = figureType(choice);
        switch (type) {
            case RECTANGLE:
                double length = readPositive("Введите длину (м): ");
                if (length == 0) {
                    return null;
                }
                double width = readPositive("Введите ширину (м): ");
                if (width == 0) {
                    return null;
                }
                return new Rectangle(length, width);
            case CIRCLE:
                double radius = readPositive("Введите радиус (м): ");
                if (radius == 0) {
                    return null;
                }
                return new Circle(radius);
            default:
                throw new IllegalArgumentException("Неизвестная форма участка.");
        }
    }

    // повтор запроса до корректного размера или отмены
    private double readPositive(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = readChoice();
            if (input == null) {
                return 0;
            }
            try {
                // различение точного нуля и ненулевого числа, округлённого до нуля в double
                BigDecimal number = new BigDecimal(input.replace(',', '.'));
                if (number.signum() == 0) {
                    return 0;
                }
                double value = number.doubleValue();
                if (value <= 0 || !Double.isFinite(value)) {
                    throw new IllegalArgumentException("Размер должен быть положительным конечным числом.");
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите число.");
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }
}
