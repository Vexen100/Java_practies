package ru.urfu.student.figures.app;

import ru.urfu.student.figures.exception.EmptyHistoryException;
import ru.urfu.student.figures.exception.InvalidAreaException;
import ru.urfu.student.figures.model.Figure;
import ru.urfu.student.figures.model.FigureResult;
import ru.urfu.student.figures.service.CalculationHistory;
import ru.urfu.student.figures.service.FigureService;

import java.io.IOException;
import java.util.List;
import java.util.Locale;

// управление консольным меню, расчётами и просмотром истории
public class ConsoleMenu {
    private static final double SMALL_AREA_THRESHOLD = 0.01;
    private static final double LARGE_AREA_THRESHOLD = 1_000_000_000;

    private final ConsoleInput input;
    private final CalculationHistory history;

    // получение компонентов ввода и истории из Main
    public ConsoleMenu(ConsoleInput input, CalculationHistory history) {
        this.input = input;
        this.history = history;
    }

    // повтор главного меню до выхода или конца ввода
    public void run() {
        while (true) {
            printMenu();
            String choice = input.readChoice();
            if (choice == null) {
                return;
            }
            if (choice.equals("1")) {
                if (!runCalculation()) {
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

    // вывод пунктов главного меню
    private void printMenu() {
        System.out.println("=== Калькулятор площадей участков ===");
        System.out.println("1. Выполнить расчет");
        System.out.println("2. Информация о программе");
        System.out.println("3. Информация о разработчике");
        System.out.println("4. Выход");
        System.out.println("5. История расчетов");
        System.out.print("Ваш выбор: ");
    }

    // один сеанс расчёта, false при конце ввода
    private boolean runCalculation() {
        // новый расчёт с пустым списком и нулевой суммой
        FigureService calculation = new FigureService();
        System.out.println("Добавляйте непересекающиеся участки. Размеры в метрах.");
        System.out.println("0 при вводе размера отменяет добавление участка.");
        while (true) {
            input.printFigureMenu();
            String choice = input.readChoice();
            if (choice == null) {
                return false;
            }
            if (choice.equals("0")) {
                break;
            }
            // повтор выбора формы при отмене или ошибке, выход при конце ввода
            if (!addFigure(calculation, choice)) {
                if (input.isInputEnded()) {
                    return false;
                }
                continue;
            }
            String next = readContinuation();
            if (next == null) {
                return false;
            }
            if (next.equals("0")) {
                break;
            }
            System.out.println();
        }
        finishCalculation(calculation);
        return true;
    }

    // добавление корректной фигуры, вывод текущей суммы
    private boolean addFigure(FigureService calculation, String choice) {
        try {
            Figure figure = input.readFigure(choice);
            if (figure == null) {
                if (!input.isInputEnded()) {
                    System.out.println("Участок не добавлен.");
                }
                return false;
            }
            calculation.add(figure);
            System.out.println("Площадь участка: " + formatArea(figure.getArea()));
            System.out.println("Текущая общая площадь: " + formatArea(calculation.getTotal()));
            return true;
        } catch (IllegalArgumentException | InvalidAreaException e) {
            System.out.println("Ошибка: " + e.getMessage());
            return false;
        }
    }

    // завершение непустого расчёта, сохранение истории и вывод итогов
    private void finishCalculation(FigureService calculation) {
        if (calculation.getCount() == 0) {
            System.out.println("Расчет не выполнен: участки не добавлены.");
            return;
        }
        try {
            // сохранение только участков завершённого расчёта
            history.add(calculation.toResults());
        } catch (IOException e) {
            System.out.println("Не удалось сохранить историю: " + e.getMessage());
        }
        printResults(calculation);
    }

    // запрос на добавление ещё одного участка: 1 — да, 0 — нет
    private String readContinuation() {
        while (true) {
            System.out.print("Добавить еще участок? (1 — да, 0 — нет): ");
            String choice = input.readChoice();
            if (choice == null || choice.equals("1") || choice.equals("0")) {
                return choice;
            }
            System.out.println("Ошибка: выберите 1 или 0.");
        }
    }

    // вывод участков, количества, минимальной, максимальной и общей площади
    private void printResults(FigureService calculation) {
        List<Figure> figures = calculation.sortedFigures();
        int count = figures.size();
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
        System.out.println("Общая площадь: " + formatArea(calculation.getTotal()));
        System.out.println("Расчет завершен.");
    }

    // форматирование площади с учётом очень малых и больших значений
    private String formatArea(double area) {
        String pattern = area < SMALL_AREA_THRESHOLD || area >= LARGE_AREA_THRESHOLD ? "%.6g" : "%.2f";
        return String.format(Locale.ROOT, pattern, area).replace('.', ',') + " м²";
    }

    // вывод истории по возрастанию площади
    private void printHistory() {
        try {
            List<FigureResult> sorted = history.sortedResults();
            System.out.println("=== История участков (по возрастанию площади) ===");
            for (FigureResult result : sorted) {
                System.out.println(result.description() + " — " + formatArea(result.area()));
            }
        } catch (EmptyHistoryException e) {
            System.out.println(e.getMessage());
        }
    }

    // вывод назначения программы и правил расчёта
    private void printProgramInfo() {
        System.out.println("Программа помогает планировать благоустройство территории:");
        System.out.println("рассчитывает площади отдельных участков и общую площадь работ.");
        System.out.println("Участки должны быть непересекающимися. Размеры вводятся в метрах.");
        System.out.println("Прямоугольник: S = длина * ширина; круг: S = pi * r * r.");
        System.out.println("После каждого участка видна текущая общая площадь.");
        System.out.println("В итогах можно сравнить наименьшую и наибольшую площади.");
        System.out.println("Площади отображаются приближенно в квадратных метрах.");
        System.out.println("Итоги упорядочены по возрастанию площади.");
        System.out.println("История содержит площади отдельных участков из файла history.csv.");
    }

    // вывод информации о разработчике
    private void printDeveloperInfo() {
        System.out.println("Разработчик: Олейников Иван");
    }
}
