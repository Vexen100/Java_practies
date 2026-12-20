// Прямоугольный участок с длиной и шириной в метрах.
public final class Rectangle extends Figure {
    // Размеры участка задаются при создании и больше не меняются.
    private final double length;
    private final double width;

    // Проверяет стороны и создаёт корректный прямоугольный участок.
    public Rectangle(double length, double width) {
        if (!Double.isFinite(length) || !Double.isFinite(width)
                || length <= 0 || width <= 0) {
            throw new IllegalArgumentException("Стороны должны быть положительными числами.");
        }
        this.length = length;
        this.width = width;
    }

    // Возвращает площадь участка.
    @Override
    public double getArea() {
        double area = length * width;
        validateArea(area);
        return area;
    }

    // Формирует строковое описание объекта.
    @Override
    public String toString() {
        return "Прямоугольный участок (" + length + " × " + width + " м)";
    }

    // Сравнивает объекты по типу и их параметрам.
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Rectangle other = (Rectangle) obj;
        return Double.compare(length, other.length) == 0
                && Double.compare(width, other.width) == 0;
    }

    // Вычисляет хеш-код по тем же параметрам, что и equals().
    @Override
    public int hashCode() {
        return 31 * Double.hashCode(length) + Double.hashCode(width);
    }
}
