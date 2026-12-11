package ru.urfu.student.figures.app;

import ru.urfu.student.figures.exception.EmptyHistoryException;
import ru.urfu.student.figures.model.Figure;
import ru.urfu.student.figures.model.FigureResult;
import ru.urfu.student.figures.service.CalculationHistory;
import ru.urfu.student.figures.service.FigureService;

import java.io.IOException;
import java.util.List;

public class ConsoleMenu {
    private final ConsoleInput input;
    private final FigureService service;
    private final CalculationHistory history;

    public ConsoleMenu(ConsoleInput input, FigureService service, CalculationHistory history) {
        this.input = input;
        this.service = service;
        this.history = history;
    }

    public void run() {
        while (true) {
            printMenu();
            String choice = input.readChoice();
            if (choice == null) {
                return;
            }
            if (choice.equals("1")) {
                if (!runCalculation()) {
                    System.out.println("До свидания!");
                    return;
                }
            } else if (choice.equals("2")) {
                printProgramInfo();
            } else if (choice.equals("3")) {
                printDeveloperInfo();
            } else if (choice.equals("4")) {
                System.out.println("До свидания!");
                return;
            } else if (choice.equals("5")) {
                printHistory();
            } else {
                System.out.println("Ошибка: выберите пункт от 1 до 5.");
            }
            System.out.println();
        }
    }

    private void printMenu() {
        System.out.println("=== Главное меню ===");
        System.out.println("1. Выполнить расчет");
        System.out.println("2. Информация о программе");
        System.out.println("3. Информация о разработчике");
        System.out.println("4. Выход");
        System.out.println("5. История расчетов");
        System.out.print("Ваш выбор: ");
    }

    private boolean runCalculation() {
        int count = input.readCount();
        if (count == 0) {
            return false;
        }

        Figure[] figures = new Figure[count];
        for (int i = 0; i < figures.length; i++) {
            System.out.println("Фигура №" + (i + 1));
            Figure figure = input.readFigure();
            if (figure == null) {
                return false;
            }
            figures[i] = figure;
        }

        try {
            history.add(service.calculate(figures));
        } catch (IOException e) {
            System.out.println("Не удалось сохранить историю: " + e.getMessage());
        }
        printResults(figures);
        return true;
    }

    private void printResults(Figure[] figures) {
        System.out.println("До сортировки:");
        printFigures(figures);

        if (figures.length >= 2) {
            System.out.println("Сравнение первых двух фигур:");
            System.out.println("equals: " + figures[0].equals(figures[1]));
            System.out.println("hashCode совпадает: "
                    + (figures[0].hashCode() == figures[1].hashCode()));
        }

        service.sort(figures);
        System.out.println("После сортировки:");
        printFigures(figures);
    }

    private void printFigures(Figure[] figures) {
        for (Figure figure : figures) {
            System.out.println(figure.toString());
            System.out.println("Площадь: " + figure.getArea());
        }
    }

    private void printHistory() {
        try {
            List<FigureResult> sorted = history.sortedResults();
            System.out.println("История расчетов по возрастанию площади:");
            for (FigureResult result : sorted) {
                System.out.println(result.description());
                System.out.println("Площадь: " + result.area());
            }
        } catch (EmptyHistoryException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private void printProgramInfo() {
        System.out.println("Программа вычисляет площади геометрических фигур.");
        System.out.println("Прямоугольник: S = a * b.");
        System.out.println("Круг: S = pi * r * r.");
        System.out.println("Размеры фигур должны быть положительными числами.");
        System.out.println("Фигуры сортируются по возрастанию площади.");
        System.out.println("Результаты сохраняются в файле history.csv.");
    }

    private void printDeveloperInfo() {
        System.out.println("Разработчик:");
        System.out.println("Олейников Иван");
    }
}
