package ru.urfu.student.figures.service;

import ru.urfu.student.figures.model.Figure;
import ru.urfu.student.figures.model.FigureResult;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FigureService {
    public List<FigureResult> calculate(Figure[] figures, int count) {
        List<FigureResult> results = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            results.add(FigureResult.fromFigure(figures[i]));
        }
        return results;
    }

    public void sort(Figure[] figures, int count) {
        Arrays.sort(figures, 0, count);
    }
}
