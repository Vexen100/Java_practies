package ru.urfu.student.figures.app;

import ru.urfu.student.figures.exception.InvalidAreaException;
import ru.urfu.student.figures.model.Circle;
import ru.urfu.student.figures.model.Figure;
import ru.urfu.student.figures.model.FigureType;
import ru.urfu.student.figures.model.Rectangle;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ConsoleInput {
    private final Scanner scanner;

    public ConsoleInput(Scanner scanner) {
        this.scanner = scanner;
    }

    public String readChoice() {
        return scanner.hasNextLine() ? scanner.nextLine().trim() : null;
    }

    public int readCount() {
        while (true) {
            System.out.print("Количество фигур (1–10000, 0 — выход): ");
            String input = readChoice();
            if (input == null || input.equals("0")) {
                return 0;
            }

            try {
                int count = Integer.parseInt(input);
                if (count < 1 || count > 10000) {
                    throw new IllegalArgumentException("Количество фигур должно быть от 1 до 10000.");
                }
                return count;
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите одно целое число.");
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }

    public Figure readFigure() {
        while (true) {
            FigureType[] types = FigureType.values();
            for (int i = 0; i < types.length; i++) {
                System.out.println((i + 1) + ". " + types[i].getName());
            }
            System.out.print("Выберите фигуру (0 — выход): ");
            String choice = readChoice();
            if (choice == null || choice.equals("0")) {
                return null;
            }

            FigureType type = null;
            for (int i = 0; i < types.length; i++) {
                if (choice.equals(Integer.toString(i + 1))) {
                    type = types[i];
                    break;
                }
            }
            if (type == null) {
                System.out.println("Ошибка: выберите пункт от 0 до " + types.length + ".");
                continue;
            }

            try {
                switch (type) {
                    case RECTANGLE:
                        double a = readPositive("Введите сторону a (0 — выход): ");
                        if (a == 0) {
                            return null;
                        }
                        double b = readPositive("Введите сторону b (0 — выход): ");
                        if (b == 0) {
                            return null;
                        }
                        return new Rectangle(a, b);
                    case CIRCLE:
                        double r = readPositive("Введите радиус (0 — выход): ");
                        if (r == 0) {
                            return null;
                        }
                        return new Circle(r);
                    default:
                        throw new IllegalArgumentException("Неизвестный тип фигуры.");
                }
            } catch (IllegalArgumentException | InvalidAreaException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }

    private double readPositive(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = readChoice();
            if (input == null || input.equals("0")) {
                return 0;
            }

            try (Scanner numberScanner = new Scanner(input)) {
                if (!numberScanner.hasNext()) {
                    System.out.println("Ошибка: введите число.");
                    continue;
                }
                double value = numberScanner.nextDouble();
                if (numberScanner.hasNext() || value <= 0 || !Double.isFinite(value)) {
                    throw new IllegalArgumentException("Введите одно положительное конечное число.");
                }
                return value;
            } catch (InputMismatchException e) {
                System.out.println("Ошибка: введите число.");
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }

}
