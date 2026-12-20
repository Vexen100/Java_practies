import java.util.Scanner;

// вычисление суммы определённых слагаемых 1 / ln(i)
public class Task1 {
    // запуск программы и выполнение основного сценария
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

        System.out.println("Сумма не определена: ln(1) = 0.");
        if (n == 1) {
            return;
        }

        // сумма только определённых слагаемых, начиная с 2
        double sum = 0;
        for (long i = 2; i <= n; i++) {
            sum += 1.0 / Math.log(i);
        }

        System.out.println("Сумма определенных слагаемых (от 2 до N): " + sum);
    }
}
