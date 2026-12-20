import java.util.Scanner;

// Вычисляет сумму определённых слагаемых 1 / ln(i).
public class Task1 {
    // Запускает программу и выполняет основной сценарий.
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите целое число N (N >= 1): ");
        if (!scanner.hasNextInt()) {
            System.out.println("Ошибка: необходимо ввести целое число.");
            return;
        }

        int n = scanner.nextInt();
        if (n < 1) {
            System.out.println("Ошибка: N должно быть не меньше 1.");
            return;
        }

        if (n == 1) {
            System.out.println("Сумма не определена: ln(1) = 0.");
            return;
        }

        // Начинаем с 2, поскольку ln(1) равен нулю.
        double sum = 0;
        for (long i = 2; i <= n; i++) {
            sum += 1.0 / Math.log(i);
        }

        System.out.println("Сумма определенных слагаемых (от 2 до N): " + sum);
    }
}
