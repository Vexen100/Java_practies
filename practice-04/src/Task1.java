// Демонстрирует создание датчиков и проверку температуры.
public class Task1 {
    // Запускает программу и выполняет основной сценарий.
    public static void main(String[] args) {
        TemperatureSensor first = new TemperatureSensor("T1", "Кабинет", 18, 25, 21);
        TemperatureSensor second = new TemperatureSensor("T2", "Зал", 15, 28, 20);

        System.out.println(first.getDescription());
        System.out.println(second.getDescription());

        first.updateTemperature(25);
        System.out.println(first.getDescription());

        // Проверяем, что недопустимые параметры вызывают исключения.
        try {
            second.updateTemperature(30);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            new TemperatureSensor("", "Кабинет", 18, 25, 20);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            new TemperatureSensor("T3", " ", 18, 25, 20);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            new TemperatureSensor("T3", "Кабинет", 25, 18, 20);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
