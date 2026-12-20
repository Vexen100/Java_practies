import java.util.Scanner;

// Калькулятор площади прямоугольника с передачей данных через массив.
public class Task5 {
    // Запускает программу и выполняет основной сценарий.
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            printMenu();
            if (!scanner.hasNextLine()) {
                return;
            }

            String choice = scanner.nextLine().trim();
            if (choice.equals("1")) {
                if (!runCalculation(scanner)) {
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
            } else {
                System.out.println("Ошибка: выберите пункт от 1 до 4.");
            }
            System.out.println();
        }
    }

    // Выводит доступные пункты главного меню.
    static void printMenu() {
        System.out.println("=== Главное меню ===");
        System.out.println("1. Выполнить расчет");
        System.out.println("2. Информация о программе");
        System.out.println("3. Информация о разработчике");
        System.out.println("4. Выход");
        System.out.print("Ваш выбор: ");
    }

    // Организует ввод двух сторон, вычисление и вывод результата.
    static boolean runCalculation(Scanner scanner) {
        // По условию массив передаёт три значения: стороны a, b и площадь.
        double[] data = new double[3];

        while (true) {
            if (!readInput(scanner, data)) {
                return false;
            }

            calculate(data);
            if (!isValidResult(data[2])) {
                System.out.println("Ошибка: не удалось вычислить площадь. Введите другие стороны.");
                continue;
            }

            printResult(data);
            return true;
        }
    }

    // Заполняет массив сторонами; false означает отмену или конец ввода.
    static boolean readInput(Scanner scanner, double[] data) {
        for (int i = 0; i < 2; i++) {
            while (true) {
                System.out.print("Введите сторону " + (i == 0 ? "a" : "b") + " (0 — выход): ");
                if (!scanner.hasNextLine()) {
                    return false;
                }

                String input = scanner.nextLine().trim();
                if (input.equals("0")) {
                    return false;
                }

                Scanner numberScanner = new Scanner(input);
                if (!numberScanner.hasNextDouble()) {
                    System.out.println("Ошибка: введите одно положительное число или 0 для выхода.");
                    continue;
                }

                double value = numberScanner.nextDouble();
                if (numberScanner.hasNext() || !isValidInput(value)) {
                    System.out.println("Ошибка: введите одно положительное число или 0 для выхода.");
                    continue;
                }

                data[i] = value;
                break;
            }
        }
        return true;
    }

    // Проверяет, что введённая сторона положительна и конечна.
    static boolean isValidInput(double value) {
        return value > 0 && Double.isFinite(value);
    }

    // Вычисляет произведение сторон и записывает площадь в массив.
    static void calculate(double[] data) {
        data[2] = data[0] * data[1];
    }

    // Проверяет допустимость вычисленной площади.
    static boolean isValidResult(double value) {
        return value > 0 && Double.isFinite(value);
    }

    // Выводит вычисленную площадь из массива данных.
    static void printResult(double[] data) {
        System.out.println("Площадь прямоугольника: " + data[2]);
    }

    // Выводит назначение программы и правила расчёта.
    static void printProgramInfo() {
        System.out.println("Программа вычисляет площадь прямоугольника: S = a * b.");
        System.out.println("Стороны должны быть положительными числами.");
    }

    // Выводит информацию о разработчике.
    static void printDeveloperInfo() {
        System.out.println("Разработчик:");
        System.out.println("Олейников Иван");
    }
}
