import java.util.Scanner;

// Формирует новый массив по правилу преобразования элементов.
public class Task3 {
    // Запускает программу и выполняет основной сценарий.
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Размер массива: ");
        if (!scanner.hasNextInt()) {
            System.out.println("Ошибка ввода.");
            return;
        }
        int n = scanner.nextInt();
        if (n < 0 || n > 10000) {
            System.out.println("Размер массива должен быть от 0 до 10000.");
            return;
        }

        // Размер массива заранее известен из ввода.
        int[] array = new int[n];
        System.out.println("Элементы массива:");
        for (int i = 0; i < array.length; i++) {
            if (!scanner.hasNextInt()) {
                System.out.println("Ошибка ввода.");
                return;
            }
            array[i] = scanner.nextInt();
        }

        int[] result = transform(array);
        System.out.print("Массив B: ");
        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i] + " ");
        }
        System.out.println();
    }

    // Создаёт новый массив, не изменяя исходный.
    static int[] transform(int[] array) {
        // В новом массиве столько же элементов, сколько в исходном.
        int[] result = new int[array.length];
        for (int i = 0; i < array.length; i++) {
            if (array[i] > 10) {
                result[i] = array[i] % 10;
            } else {
                result[i] = array[i] + 9;
            }
        }
        return result;
    }
}
