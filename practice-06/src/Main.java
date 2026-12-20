import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Scanner;

// консольный калькулятор: меню, ввод и расчёт площадей
public class Main {
    private static final double SMALL_AREA_THRESHOLD = 0.01;
    private static final double LARGE_AREA_THRESHOLD = 1_000_000_000;

    // запуск программы и выполнение основного сценария
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            runMenu(scanner);
        } catch (NoSuchElementException e) {
            System.out.println("Ввод завершен.");
        }
    }

    // обработка пунктов главного меню
    static void runMenu(Scanner scanner) {
        List<FigureResult> history = new ArrayList<>();

        while (true) {
            printMenu();
            String choice = readChoice(scanner);
            switch (choice) {
                case "1":
                    runCalculation(scanner, history);
                    break;
                case "2":
                    printProgramInfo();
                    break;
                case "3":
                    printDeveloperInfo();
                    break;
                case "4":
                    System.out.println("До свидания!");
                    return;
                case "5":
                    printHistory(history);
                    break;
                default:
                    System.out.println("Ошибка: выберите пункт от 1 до 5.");
            }
            System.out.println();
        }
    }

    // вывод пунктов главного меню
    static void printMenu() {
        System.out.println("=== Калькулятор площадей участков ===");
        System.out.println("1. Выполнить расчет");
        System.out.println("2. Информация о программе");
        System.out.println("3. Информация о разработчике");
        System.out.println("4. Выход");
        System.out.println("5. История расчетов");
        System.out.print("Ваш выбор: ");
    }

    // один сеанс расчёта
    static void runCalculation(Scanner scanner, List<FigureResult> history) {
        // увеличение списка по мере добавления участков
        List<Figure> figures = new ArrayList<>();
        double total = 0;
        System.out.println("Добавляйте непересекающиеся участки. Размеры в метрах.");
        System.out.println("0 при вводе размера отменяет добавление участка.");
        while (true) {
            printFigureMenu();
            String choice = readChoice(scanner);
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
                // проверка суммы перед изменением списка, сохранение текущего расчёта при ошибке
                if (!Double.isFinite(total + area)) {
                    System.out.println("Ошибка: общая площадь слишком велика.");
                    continue;
                }
                figures.add(figure);
                total += area;
                System.out.println("Площадь участка: " + formatArea(area));
                System.out.println("Текущая общая площадь: " + formatArea(total));
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage());
                continue;
            }
            if (!askToContinue(scanner)) {
                break;
            }
            System.out.println();
        }
        if (figures.isEmpty()) {
            System.out.println("Расчет не выполнен: участки не добавлены.");
            return;
        }
        for (Figure figure : figures) {
            history.add(FigureResult.fromFigure(figure));
        }
        printResults(figures, total);
    }

    // запрос на добавление ещё одного участка: 1 — да, 0 — нет
    static boolean askToContinue(Scanner scanner) {
        while (true) {
            System.out.print("Добавить еще участок? (1 — да, 0 — нет): ");
            String choice = readChoice(scanner);
            if (choice.equals("1")) {
                return true;
            }
            if (choice.equals("0")) {
                return false;
            }
            System.out.println("Ошибка: выберите 1 или 0.");
        }
    }

    // вывод участков, количества, минимальной, максимальной и общей площади
    static void printResults(List<Figure> figures, double total) {
        int count = figures.size();
        // естественная сортировка по площади через Comparable
        Collections.sort(figures);
        System.out.println("=== Итоги расчета ===");
        System.out.println("Количество участков: " + count);
        System.out.println("Участки по возрастанию площади:");
        for (int i = 0; i < count; i++) {
            Figure figure = figures.get(i);
            double area = figure.getArea();
            System.out.println((i + 1) + ". " + figure + " — " + formatArea(area));
        }
        if (count > 1) {
            System.out.println("Наименьшая площадь: " + formatArea(figures.get(0).getArea()));
            System.out.println("Наибольшая площадь: " + formatArea(figures.get(count - 1).getArea()));
        }
        System.out.println("Общая площадь: " + formatArea(total));
        System.out.println("Расчет завершен.");
    }

    // форматирование площади с учётом очень малых и больших значений
    static String formatArea(double area) {
        String pattern = area < SMALL_AREA_THRESHOLD || area >= LARGE_AREA_THRESHOLD ? "%.6g" : "%.2f";
        return String.format(Locale.ROOT, pattern, area).replace('.', ',') + " м²";
    }

    // вывод истории по возрастанию площади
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

    // вывод назначения программы и правил расчёта
    static void printProgramInfo() {
        System.out.println("Программа помогает планировать благоустройство территории:");
        System.out.println("рассчитывает площади отдельных участков и общую площадь работ.");
        System.out.println("Участки должны быть непересекающимися. Размеры вводятся в метрах.");
        System.out.println("Прямоугольник: S = длина * ширина; круг: S = pi * r * r.");
        System.out.println("После каждого участка видна текущая общая площадь.");
        System.out.println("В итогах можно сравнить наименьшую и наибольшую площади.");
        System.out.println("Площади отображаются приближенно в квадратных метрах.");
        System.out.println("Итоги упорядочены по возрастанию площади.");
        System.out.println("История содержит площади отдельных участков за текущий запуск.");
    }

    // вывод информации о разработчике
    static void printDeveloperInfo() {
        System.out.println("Разработчик: Олейников Иван");
    }

    // чтение строки без крайних пробелов
    static String readChoice(Scanner scanner) {
        return scanner.nextLine().trim();
    }

    // вывод форм участков и команды завершения
    static void printFigureMenu() {
        System.out.println("1. " + FigureType.RECTANGLE.getDisplayName());
        System.out.println("2. " + FigureType.CIRCLE.getDisplayName());
        System.out.println("0. Завершить расчет");
        System.out.print("Выберите форму участка: ");
    }

    // чтение размеров и создание фигуры, null при отмене
    static Figure readFigure(Scanner scanner, String choice) {
        FigureType type = switch (choice) {
            case "1" -> FigureType.RECTANGLE;
            case "2" -> FigureType.CIRCLE;
            default -> throw new IllegalArgumentException("Неизвестная форма участка.");
        };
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

    // повтор запроса до корректного размера или отмены
    static double readPositive(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = readChoice(scanner).replace(',', '.');
            if (input.equals("0") || input.equals("0.0")) {
                return 0;
            }
            try {
                double value = Double.parseDouble(input);
                if (value > 0 && Double.isFinite(value)) {
                    return value;
                }
                System.out.println("Ошибка: введите положительное конечное число.");
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите число.");
            }
        }
    }
}
