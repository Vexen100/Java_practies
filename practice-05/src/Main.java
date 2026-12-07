import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Figure rectangle = new Rectangle(3, 4);
        Figure circle = new Circle(2);
        Figure[] figures = {rectangle, circle, new Rectangle(5, 2)};

        System.out.println("До сортировки:");
        printFigures(figures);

        Arrays.sort(figures);

        System.out.println("После сортировки:");
        printFigures(figures);
    }

    static void printFigures(Figure[] figures) {
        for (Figure figure : figures) {
            System.out.println(figure + ", площадь: " + figure.getArea());
        }
    }
}
