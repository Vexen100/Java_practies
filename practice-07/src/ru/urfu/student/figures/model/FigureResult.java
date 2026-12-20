package ru.urfu.student.figures.model;

// Неизменяемый результат расчёта одного участка для истории.
public record FigureResult(FigureType type, String description, double area)
        implements Comparable<FigureResult> {
    // Проверяет компоненты записи перед созданием результата.
    public FigureResult {
        if (type == null || description == null || description.isBlank()) {
            throw new IllegalArgumentException("Не указаны данные фигуры.");
        }
        Figure.validateArea(area);
    }

    // Создаёт запись истории из готовой фигуры.
    public static FigureResult fromFigure(Figure figure) {
        return new FigureResult(figure.getType(), figure.toString(), figure.getArea());
    }

    // Сравнивает объекты по площади для стандартной сортировки.
    @Override
    public int compareTo(FigureResult other) {
        return Double.compare(area, other.area);
    }
}
