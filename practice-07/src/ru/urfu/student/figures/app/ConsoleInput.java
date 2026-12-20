package ru.urfu.student.figures.app;

import ru.urfu.student.figures.model.Circle;
import ru.urfu.student.figures.model.Figure;
import ru.urfu.student.figures.model.FigureType;
import ru.urfu.student.figures.model.Rectangle;

import java.util.Scanner;

// чтение и проверка ввода, создание фигур выбранного типа
public class ConsoleInput {
    private final Scanner scanner;

    // передача общего Scanner для консольного ввода
    public ConsoleInput(Scanner scanner) {
        this.scanner = scanner;
    }

    // чтение строки без крайних пробелов
    public String readChoice() {
        return scanner.nextLine().trim();
    }

    // вывод форм участков и команды завершения
    public void printFigureMenu() {
        System.out.println("1. " + FigureType.RECTANGLE.getName());
        System.out.println("2. " + FigureType.CIRCLE.getName());
        System.out.println("0. Завершить расчет");
        System.out.print("Выберите форму участка: ");
    }

    // преобразование номера пункта меню в значение enum
    private FigureType figureType(String choice) {
        return switch (choice) {
            case "1" -> FigureType.RECTANGLE;
            case "2" -> FigureType.CIRCLE;
            default -> throw new IllegalArgumentException("Неизвестная форма участка.");
        };
    }

    // чтение размеров и создание фигуры, null при отмене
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
            String input = readChoice().replace(',', '.');
            if (input.equals("0") || input.equals("0.0")) {
                return 0;
            }
            try {
                double value = Double.parseDouble(input);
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
