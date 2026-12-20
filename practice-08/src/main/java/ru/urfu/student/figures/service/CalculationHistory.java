package ru.urfu.student.figures.service;

import ru.urfu.student.figures.exception.EmptyHistoryException;
import ru.urfu.student.figures.model.FigureResult;
import ru.urfu.student.figures.storage.CsvHistoryStorage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Хранит результаты завершённых расчётов и выдаёт их по площади.
public class CalculationHistory {
    private final CsvHistoryStorage storage;
    private List<FigureResult> results;

    // Загружает сохранённые результаты при создании истории.
    public CalculationHistory(CsvHistoryStorage storage) throws IOException {
        this.storage = storage;
        results = storage.load();
    }

    // Дополняет историю и обновляет её только после успешной записи.
    public void add(List<FigureResult> newResults) throws IOException {
        // При ошибке записи старая история в памяти остаётся неизменной.
        List<FigureResult> updated = new ArrayList<>(results);
        updated.addAll(newResults);
        storage.save(updated);
        results = updated;
    }

    // Возвращает отсортированную копию истории или исключение, если она пуста.
    public List<FigureResult> sortedResults() throws EmptyHistoryException {
        if (results.isEmpty()) {
            throw new EmptyHistoryException("История расчетов пуста.");
        }
        List<FigureResult> sorted = new ArrayList<>(results);
        Collections.sort(sorted);
        return sorted;
    }
}
