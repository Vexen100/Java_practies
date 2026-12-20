// демонстрация равенства, хеш-кода и описания фигур
public class Task3Demo {
    // запуск программы и выполнение основного сценария
    public static void main(String[] args) {
        Figure first = new Rectangle(4, 3);
        Figure second = new Rectangle(4, 3);
        Figure third = new Circle(3);
        // массив родительского типа из трёх объектов для демонстрации полиморфизма
        Figure[] figures = {first, second, third};
        for (Figure figure : figures) {
            System.out.println(figure.toString() + " — площадь: " + figure.getArea() + " м²");
        }
        System.out.println("Равные параметры: " + first.equals(second));
        System.out.println("Совпадают hashCode: " + (first.hashCode() == second.hashCode()));
        System.out.println("Разные фигуры: " + !first.equals(third));
    }
}
