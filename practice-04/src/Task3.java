public class Task3 {
    public static void main(String[] args) {
        Figure rectangle = new Rectangle(3, 4);
        Figure circle = new Circle(2);
        Figure[] figures = {rectangle, circle, new Rectangle(5, 2)};

        for (Figure figure : figures) {
            System.out.println(figure.toString());
            System.out.println("Площадь: " + figure.getArea());
        }

        Figure sameRectangle = new Rectangle(3, 4);
        System.out.println("equals: " + rectangle.equals(sameRectangle));
        System.out.println("hashCode совпадает: "
                + (rectangle.hashCode() == sameRectangle.hashCode()));
    }
}
