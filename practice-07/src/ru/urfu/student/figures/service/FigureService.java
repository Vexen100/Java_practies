package ru.urfu.student.figures.service;

import ru.urfu.student.figures.exception.InvalidAreaException;
import ru.urfu.student.figures.model.Figure;
import ru.urfu.student.figures.model.FigureResult;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FigureService {
    public static final int MAX_FIGURES = 10_000;

    private final Figure[] figures = new Figure[MAX_FIGURES];
    private int count;
    private double total;

    public void add(Figure figure) {
        if (figure == null || isFull()) {
            throw new IllegalArgumentException("Невозможно добавить участок.");
        }
        double updatedTotal = total + figure.getArea();
        if (!Double.isFinite(updatedTotal)) {
            throw new InvalidAreaException("Общая площадь слишком велика.");
        }
        figures[count] = figure;
        count++;
        total = updatedTotal;
    }

    public int getCount() {
        return count;
    }

    public double getTotal() {
        return total;
    }

    public boolean isFull() {
        return count == figures.length;
    }

    public List<FigureResult> toResults() {
        List<FigureResult> results = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            results.add(FigureResult.fromFigure(figures[i]));
        }
        return results;
    }

    public Figure[] sortedFigures() {
        Figure[] sorted = Arrays.copyOf(figures, count);
        Arrays.sort(sorted);
        return sorted;
    }
}
