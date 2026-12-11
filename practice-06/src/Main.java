import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        List<FigureResult> history = new ArrayList<>();

        while (true) {
            printMenu();
            if (!scanner.hasNextLine()) {
                return;
            }

            String choice = scanner.nextLine().trim();
            if (choice.equals("1")) {
                if (!runCalculation(scanner, history)) {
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
                printHistory(history);
            } else {
                System.out.println("Ошибка: выберите пункт от 1 до 5.");
            }
            System.out.println();
        }
    }

    static void printMenu() {
        System.out.println("=== Главное меню ===");
        System.out.println("1. Выполнить расчет");
        System.out.println("2. Информация о программе");
        System.out.println("3. Информация о разработчике");
        System.out.println("4. Выход");
        System.out.println("5. История расчетов");
        System.out.print("Ваш выбор: ");
    }

    static boolean runCalculation(Scanner scanner, List<FigureResult> history) {
        int count = readCount(scanner);
        if (count == 0) {
            return false;
        }

        Figure[] figures = new Figure[count];
        for (int i = 0; i < figures.length; i++) {
            System.out.println("Фигура №" + (i + 1));
            Figure figure = readFigure(scanner);
            if (figure == null) {
                return false;
            }
            figures[i] = figure;
        }

        for (Figure figure : figures) {
            history.add(FigureResult.fromFigure(figure));
        }
        printResults(figures);
        return true;
    }

    static int readCount(Scanner scanner) {
        while (true) {
            System.out.print("Количество фигур (1–10000, 0 — выход): ");
            if (!scanner.hasNextLine()) {
                return 0;
            }
            String input = scanner.nextLine().trim();
            if (input.equals("0")) {
                return 0;
            }

            try (Scanner numberScanner = new Scanner(input)) {
                if (numberScanner.hasNextInt()) {
                    int count = numberScanner.nextInt();
                    if (count > 0 && count <= 10000 && !numberScanner.hasNext()) {
                        return count;
                    }
                }
            }
            System.out.println("Ошибка: введите целое число от 1 до 10000 или 0 для выхода.");
        }
    }

    static Figure readFigure(Scanner scanner) {
        while (true) {
            FigureType[] types = FigureType.values();
            for (int i = 0; i < types.length; i++) {
                System.out.println((i + 1) + ". " + types[i].getName());
            }
            System.out.print("Выберите фигуру (0 — выход): ");
            if (!scanner.hasNextLine()) {
                return null;
            }
            String choice = scanner.nextLine().trim();
            if (choice.equals("0")) {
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
                        double a = readPositive(scanner, "Введите сторону a (0 — выход): ");
                        if (a == 0) {
                            return null;
                        }
                        double b = readPositive(scanner, "Введите сторону b (0 — выход): ");
                        if (b == 0) {
                            return null;
                        }
                        return new Rectangle(a, b);
                    case CIRCLE:
                        double r = readPositive(scanner, "Введите радиус (0 — выход): ");
                        if (r == 0) {
                            return null;
                        }
                        return new Circle(r);
                    default:
                        throw new IllegalArgumentException("Неизвестный тип фигуры.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }

    static double readPositive(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (!scanner.hasNextLine()) {
                return 0;
            }
            String input = scanner.nextLine().trim();
            if (input.equals("0")) {
                return 0;
            }

            try (Scanner numberScanner = new Scanner(input)) {
                if (numberScanner.hasNextDouble()) {
                    double value = numberScanner.nextDouble();
                    if (!numberScanner.hasNext() && value > 0 && Double.isFinite(value)) {
                        return value;
                    }
                }
            }
            System.out.println("Ошибка: введите одно положительное конечное число или 0 для выхода.");
        }
    }

    static void printResults(Figure[] figures) {
        System.out.println("До сортировки:");
        printFigures(figures);

        if (figures.length >= 2) {
            System.out.println("Сравнение первых двух фигур:");
            System.out.println("equals: " + figures[0].equals(figures[1]));
            System.out.println("hashCode совпадает: "
                    + (figures[0].hashCode() == figures[1].hashCode()));
        }

        Arrays.sort(figures);
        System.out.println("После сортировки:");
        printFigures(figures);
    }

    static void printFigures(Figure[] figures) {
        for (Figure figure : figures) {
            System.out.println(figure.toString());
            System.out.println("Площадь: " + figure.getArea());
        }
    }

    static void printHistory(List<FigureResult> history) {
        if (history.isEmpty()) {
            System.out.println("История расчетов пуста.");
            return;
        }
        List<FigureResult> sorted = new ArrayList<>(history);
        Collections.sort(sorted);
        System.out.println("История расчетов по возрастанию площади:");
        for (FigureResult result : sorted) {
            System.out.println(result.description());
            System.out.println("Площадь: " + result.area());
        }
    }

    static void printProgramInfo() {
        System.out.println("Программа вычисляет площади геометрических фигур.");
        System.out.println("Прямоугольник: S = a * b.");
        System.out.println("Круг: S = pi * r * r.");
        System.out.println("Размеры фигур должны быть положительными числами.");
        System.out.println("Фигуры сортируются по возрастанию площади.");
        System.out.println("Результаты сохраняются в истории текущего запуска.");
    }

    static void printDeveloperInfo() {
        System.out.println("Разработчик:");
        System.out.println("Олейников Иван");
    }
}
