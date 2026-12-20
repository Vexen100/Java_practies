package ru.urfu.student.figures.app;

import ru.urfu.student.figures.model.Circle;
import ru.urfu.student.figures.model.Figure;
import ru.urfu.student.figures.model.FigureType;
import ru.urfu.student.figures.model.Rectangle;

import java.math.BigDecimal;
import java.util.Scanner;

// Читает и проверяет ввод, создаёт фигуры выбранного типа.
public class ConsoleInput {
    private final Scanner scanner;
    // Флаг нужен, чтобы отличить EOF от отмены ввода размера.
    private boolean inputEnded;

    // Получает Scanner, общий для консольного ввода.
    public ConsoleInput(Scanner scanner) {
        this.scanner = scanner;
    }

    // Читает строку; при конце ввода возвращает null и устанавливает флаг.
    public String readChoice() {
        if (!scanner.hasNextLine()) {
            inputEnded = true;
            return null;
        }
        return scanner.nextLine().trim();
    }

    // Позволяет отличить конец потока ввода от обычной отмены.
    public boolean isInputEnded() {
        return inputEnded;
    }

    // Выводит доступные формы участков и команду завершения.
    public void printFigureMenu() {
        // Массив всех известных форм уже предоставляется перечислением.
        FigureType[] types = FigureType.values();
        for (int i = 0; i < types.length; i++) {
            System.out.println((i + 1) + ". " + types[i].getName());
        }
        System.out.println("0. Завершить расчет");
        System.out.print("Выберите форму участка: ");
    }

    // Преобразует номер пункта меню в значение перечисления.
    private FigureType figureType(String choice) {
        FigureType[] types = FigureType.values();
        for (int i = 0; i < types.length; i++) {
            if (Integer.toString(i + 1).equals(choice)) {
                return types[i];
            }
        }
        throw new IllegalArgumentException("Неизвестная форма участка.");
    }

    // Читает размеры и создаёт фигуру; null означает отмену или конец ввода.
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

    // Повторяет запрос до корректного размера или команды отмены.
    private double readPositive(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = readChoice();
            if (input == null) {
                return 0;
            }
            try {
                // Точный ноль отделяем от ненулевого числа, округляющегося до нуля в double.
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
