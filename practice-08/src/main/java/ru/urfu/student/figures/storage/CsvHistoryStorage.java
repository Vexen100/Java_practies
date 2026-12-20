package ru.urfu.student.figures.storage;

import ru.urfu.student.figures.exception.InvalidAreaException;
import ru.urfu.student.figures.model.FigureResult;
import ru.urfu.student.figures.model.FigureType;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVPrinter;
import org.apache.commons.csv.CSVRecord;

import java.io.IOException;
import java.io.Reader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

// Читает и сохраняет историю участков в CSV-файле.
public class CsvHistoryStorage {
    private final Path file;

    // Запоминает абсолютный путь к файлу истории.
    public CsvHistoryStorage(Path file) {
        this.file = file.toAbsolutePath();
    }

    // Загружает историю из CSV; отсутствующий файл означает пустую историю.
    public List<FigureResult> load() throws IOException {
        try (Reader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8);
             CSVParser parser = CSVFormat.DEFAULT.parse(reader)) {
            // Читаем записи по одной, не создавая второй список всех строк файла.
            Iterator<CSVRecord> rows = parser.iterator();
            if (!rows.hasNext() || !isHeader(rows.next())) {
                throw new IOException("Некорректный заголовок файла истории.");
            }
            List<FigureResult> results = new ArrayList<>();
            while (rows.hasNext()) {
                results.add(readResult(rows.next()));
            }
            return results;
        } catch (NoSuchFileException e) {
            return new ArrayList<>();
        } catch (UncheckedIOException e) {
            throw e.getCause();
        }
    }

    // Проверяет названия и количество столбцов CSV.
    private boolean isHeader(CSVRecord row) {
        return row.size() == 3 && row.get(0).equals("type")
                && row.get(1).equals("description") && row.get(2).equals("area");
    }

    // Преобразует строку CSV в проверенную запись результата.
    private FigureResult readResult(CSVRecord row) throws IOException {
        if (row.size() != 3) {
            throw new IOException("Неверное количество полей в записи " + row.getRecordNumber());
        }
        try {
            FigureType type = FigureType.valueOf(row.get(0));
            double area = Double.parseDouble(row.get(2));
            return new FigureResult(type, row.get(1), area);
        } catch (IllegalArgumentException | InvalidAreaException e) {
            throw new IOException("Некорректная запись " + row.getRecordNumber(), e);
        }
    }

    // Записывает историю во временный файл и заменяет основной после успеха.
    public void save(List<FigureResult> results) throws IOException {
        // Временный файл создаётся рядом с основным для безопасной замены.
        Path temporary = Files.createTempFile(file.getParent(), "history-", ".tmp");
        try {
            try (CSVPrinter printer = CSVFormat.DEFAULT.print(temporary, StandardCharsets.UTF_8)) {
                printer.printRecord("type", "description", "area");
                for (FigureResult result : results) {
                    printer.printRecord(result.type().name(), result.description(), result.area());
                }
            }
            // Сначала пробуем атомарную замену, если файловая система её поддерживает.
            try {
                Files.move(temporary, file, StandardCopyOption.REPLACE_EXISTING,
                        StandardCopyOption.ATOMIC_MOVE);
            } catch (AtomicMoveNotSupportedException e) {
                Files.move(temporary, file, StandardCopyOption.REPLACE_EXISTING);
            }
        } finally {
            Files.deleteIfExists(temporary);
        }
    }
}
