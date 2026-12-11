package ru.urfu.student.figures.service;

import ru.urfu.student.figures.model.Figure;
import ru.urfu.student.figures.model.FigureResult;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FigureService {
    public List<FigureResult> calculate(Figure[] figures) {
        List<FigureResult> results = new ArrayList<>();
        for (Figure figure : figures) {
            results.add(FigureResult.fromFigure(figure));
        }
        return results;
    }

    public void sort(Figure[] figures) {
        Arrays.sort(figures);
    }
}
