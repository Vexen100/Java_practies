import java.util.Scanner;

// Выводит цифры положительного целого числа справа налево.
public class Task3 {
    // Запускает программу и выполняет основной сценарий.
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите целое число N (N > 0): ");
        if (!scanner.hasNextInt()) {
            System.out.println("Ошибка: нужно ввести целое число.");
            return;
        }

        int n = scanner.nextInt();
        if (n <= 0) {
            System.out.println("Ошибка: N должно быть больше нуля.");
            return;
        }

        System.out.print("Цифры справа налево: ");
        // Остаток от деления даёт последнюю цифру, деление убирает её.
        while (n > 0) {
            int digit = n % 10;
            System.out.print(digit);
            n /= 10;
            if (n > 0) {
                System.out.print(" ");
            }
        }
        System.out.println();
    }
}
