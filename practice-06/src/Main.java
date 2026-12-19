import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    private static final int MAX_FIGURES = 10_000;
    private static final double SMALL_AREA_THRESHOLD = 0.01;
    private static final double LARGE_AREA_THRESHOLD = 1_000_000_000;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<FigureResult> history = new ArrayList<>();

        while (true) {
            printMenu();
            String choice = readChoice(scanner);
            if (choice == null) {
                return;
            }
            if (choice.equals("1")) {
                if (!runCalculation(scanner, history)) {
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
        System.out.println("=== Калькулятор площадей участков ===");
        System.out.println("1. Выполнить расчет");
        System.out.println("2. Информация о программе");
        System.out.println("3. Информация о разработчике");
        System.out.println("4. Выход");
        System.out.println("5. История расчетов");
        System.out.print("Ваш выбор: ");
    }

    static boolean runCalculation(Scanner scanner, List<FigureResult> history) {
        Figure[] figures = new Figure[MAX_FIGURES];
        int count = 0;
        double total = 0;
        System.out.println("Добавляйте непересекающиеся участки. Размеры в метрах.");
        System.out.println("0 при вводе размера отменяет добавление участка.");
        while (count < figures.length) {
            printFigureMenu();
            String choice = readChoice(scanner);
            if (choice == null) {
                return false;
            }
            if (choice.equals("0")) {
                break;
            }
            try {
                Figure figure = readFigure(scanner, choice);
                if (figure == null) {
                    System.out.println("Участок не добавлен.");
                    continue;
                }
                double area = figure.getArea();
                if (!Double.isFinite(total + area)) {
                    System.out.println("Ошибка: общая площадь слишком велика.");
                    continue;
                }
                figures[count] = figure;
                count++;
                total += area;
                System.out.println("Площадь участка: " + formatArea(area));
                System.out.println("Текущая общая площадь: " + formatArea(total));
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage());
                continue;
            }
            if (count < figures.length) {
                String next = readContinuation(scanner);
                if (next == null) {
                    return false;
                }
                if (next.equals("0")) {
                    break;
                }
                System.out.println();
            }
        }
        if (count == 0) {
            System.out.println("Расчет не выполнен: участки не добавлены.");
            return true;
        }
        if (count == figures.length) {
            System.out.println("Достигнут предел: " + MAX_FIGURES + " участков.");
        }
        for (int i = 0; i < count; i++) {
            history.add(FigureResult.fromFigure(figures[i]));
        }
        printResults(figures, count, total);
        return true;
    }

    static String readContinuation(Scanner scanner) {
        while (true) {
            System.out.print("Добавить еще участок? (1 — да, 0 — нет): ");
            String choice = readChoice(scanner);
            if (choice == null || choice.equals("1") || choice.equals("0")) {
                return choice;
            }
            System.out.println("Ошибка: выберите 1 или 0.");
        }
    }

    static void printResults(Figure[] figures, int count, double total) {
        Arrays.sort(figures, 0, count);
        System.out.println("=== Итоги расчета ===");
        System.out.println("Количество участков: " + count);
        System.out.println("Участки по возрастанию площади:");
        for (int i = 0; i < count; i++) {
            Figure figure = figures[i];
            double area = figure.getArea();
            System.out.println((i + 1) + ". " + figure + " — " + formatArea(area));
        }
        if (count > 1) {
            System.out.println("Наименьшая площадь: " + formatArea(figures[0].getArea()));
            System.out.println("Наибольшая площадь: " + formatArea(figures[count - 1].getArea()));
        }
        System.out.println("Общая площадь: " + formatArea(total));
        System.out.println("Расчет завершен.");
    }

    static String formatArea(double area) {
        String pattern = area < SMALL_AREA_THRESHOLD || area >= LARGE_AREA_THRESHOLD ? "%.6g" : "%.2f";
        return String.format(Locale.ROOT, pattern, area).replace('.', ',') + " м²";
    }

    static void printHistory(List<FigureResult> history) {
        if (history.isEmpty()) {
            System.out.println("История расчетов пуста.");
            return;
        }
        List<FigureResult> sorted = new ArrayList<>(history);
        Collections.sort(sorted);
        System.out.println("=== История участков (по возрастанию площади) ===");
        for (FigureResult result : sorted) {
            System.out.println(result.description() + " — " + formatArea(result.area()));
        }
    }

    static void printProgramInfo() {
        System.out.println("Программа помогает планировать благоустройство территории:");
        System.out.println("рассчитывает площади отдельных участков и общую площадь работ.");
        System.out.println("Участки должны быть непересекающимися. Размеры вводятся в метрах.");
        System.out.println("Прямоугольник: S = длина * ширина; круг: S = pi * r * r.");
        System.out.println("После каждого участка видна текущая общая площадь.");
        System.out.println("В итогах можно сравнить наименьшую и наибольшую площади.");
        System.out.println("За один расчет можно добавить до " + MAX_FIGURES + " участков.");
        System.out.println("Площади отображаются приближенно в квадратных метрах.");
        System.out.println("Итоги упорядочены по возрастанию площади.");
        System.out.println("История содержит площади отдельных участков за текущий запуск.");
    }

    static void printDeveloperInfo() {
        System.out.println("Разработчик: Олейников Иван");
    }

    static String readChoice(Scanner scanner) {
        return scanner.hasNextLine() ? scanner.nextLine().trim() : null;
    }

    static void printFigureMenu() {
        FigureType[] types = FigureType.values();
        for (int i = 0; i < types.length; i++) {
            System.out.println((i + 1) + ". " + types[i].getName());
        }
        System.out.println("0. Завершить расчет");
        System.out.print("Выберите форму участка: ");
    }

    static Figure readFigure(Scanner scanner, String choice) {
        FigureType type = null;
        FigureType[] types = FigureType.values();
        for (int i = 0; i < types.length; i++) {
            if (Integer.toString(i + 1).equals(choice)) {
                type = types[i];
                break;
            }
        }
        if (type == null) {
            throw new IllegalArgumentException("Неизвестная форма участка.");
        }
        switch (type) {
            case RECTANGLE:
                double length = readPositive(scanner, "Введите длину (м): ");
                if (length == 0) {
                    return null;
                }
                double width = readPositive(scanner, "Введите ширину (м): ");
                if (width == 0) {
                    return null;
                }
                return new Rectangle(length, width);
            case CIRCLE:
                double radius = readPositive(scanner, "Введите радиус (м): ");
                if (radius == 0) {
                    return null;
                }
                return new Circle(radius);
            default:
                throw new IllegalArgumentException("Неизвестная форма участка.");
        }
    }

    static double readPositive(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = readChoice(scanner);
            if (input == null) {
                return 0;
            }
            try (Scanner numberScanner = new Scanner(input.replace(',', '.'))) {
                numberScanner.useLocale(Locale.ROOT);
                if (numberScanner.hasNextBigDecimal()) {
                    BigDecimal number = numberScanner.nextBigDecimal();
                    if (!numberScanner.hasNext()) {
                        double value = number.doubleValue();
                        if (number.signum() == 0 || (value > 0 && Double.isFinite(value))) {
                            return value;
                        }
                    }
                }
            }
            System.out.println("Ошибка: введите положительное конечное число.");
        }
    }
}
