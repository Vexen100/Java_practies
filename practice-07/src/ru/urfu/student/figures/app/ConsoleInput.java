package ru.urfu.student.figures.app;

import ru.urfu.student.figures.model.Circle;
import ru.urfu.student.figures.model.Figure;
import ru.urfu.student.figures.model.FigureType;
import ru.urfu.student.figures.model.Rectangle;

import java.util.Scanner;

public class ConsoleInput {
    private final Scanner scanner;

    public ConsoleInput(Scanner scanner) {
        this.scanner = scanner;
    }

    public String readChoice() {
        return scanner.hasNextLine() ? scanner.nextLine().trim() : null;
    }

    public void printFigureMenu() {
        FigureType[] types = FigureType.values();
        for (int i = 0; i < types.length; i++) {
            System.out.println((i + 1) + ". " + types[i].getName());
        }
        System.out.println("0. Завершить расчет");
        System.out.print("Выберите форму участка: ");
    }

    public Figure readFigure(String choice) {
        FigureType type = choice.equals("1") ? FigureType.RECTANGLE : FigureType.CIRCLE;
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

    private double readPositive(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = readChoice();
            if (input == null || input.equals("0")) {
                return 0;
            }
            try {
                double value = Double.parseDouble(input.replace(',', '.'));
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
