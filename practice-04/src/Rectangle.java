public final class Rectangle extends Figure {
    private final double length;
    private final double width;

    public Rectangle(double length, double width) {
        if (!Double.isFinite(length) || !Double.isFinite(width)
                || length <= 0 || width <= 0) {
            throw new IllegalArgumentException("Стороны должны быть положительными числами.");
        }
        this.length = length;
        this.width = width;
    }

    @Override
    public double getArea() {
        double area = length * width;
        validateArea(area);
        return area;
    }

    @Override
    public String toString() {
        return "Прямоугольный участок (" + length + " × " + width + " м)";
    }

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

    @Override
    public int hashCode() {
        return 31 * Double.hashCode(length) + Double.hashCode(width);
    }
}
