package ru.urfu.student.figures.service;

import ru.urfu.student.figures.exception.EmptyHistoryException;
import ru.urfu.student.figures.model.FigureResult;
import ru.urfu.student.figures.storage.CsvHistoryStorage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// хранение результатов завершённых расчётов, сортировка по площади
public class CalculationHistory {
    private final CsvHistoryStorage storage;
    private List<FigureResult> results;

    // загрузка сохранённых результатов при создании истории
    public CalculationHistory(CsvHistoryStorage storage) throws IOException {
        this.storage = storage;
        results = storage.load();
    }

    // добавление результатов, обновление истории после успешной записи
    public void add(List<FigureResult> newResults) throws IOException {
        // сохранение прежней истории в памяти при ошибке записи
        List<FigureResult> updated = new ArrayList<>(results);
        updated.addAll(newResults);
        storage.save(updated);
        results = updated;
    }

    // сортировка копии истории, исключение при отсутствии результатов
    public List<FigureResult> sortedResults() throws EmptyHistoryException {
        if (results.isEmpty()) {
            throw new EmptyHistoryException("История расчетов пуста.");
        }
        List<FigureResult> sorted = new ArrayList<>(results);
        Collections.sort(sorted);
        return sorted;
    }
}
