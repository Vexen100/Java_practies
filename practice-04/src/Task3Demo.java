// Демонстрация равенства, хеш-кода и описания фигур.
public class Task3Demo {
    // Запускает программу и выполняет основной сценарий.
    public static void main(String[] args) {
        Figure first = new Rectangle(4, 3);
        Figure second = new Rectangle(4, 3);
        Figure third = new Circle(3);
        System.out.println(first.toString());
        System.out.println("Равные параметры: " + first.equals(second));
        System.out.println("Совпадают hashCode: " + (first.hashCode() == second.hashCode()));
        System.out.println("Разные фигуры: " + !first.equals(third));
    }
}
