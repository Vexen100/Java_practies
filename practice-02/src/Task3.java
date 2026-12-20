import java.util.Scanner;

// вывод цифр положительного целого числа справа налево
public class Task3 {
    // запуск программы и выполнение основного сценария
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
        // получение последней цифры по остатку, удаление цифры делением на 10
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
