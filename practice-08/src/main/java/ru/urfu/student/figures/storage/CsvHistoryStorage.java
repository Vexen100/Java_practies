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
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;

public class CsvHistoryStorage {
    private final Path file;

    public CsvHistoryStorage(Path file) {
        this.file = file.toAbsolutePath();
    }

    public List<FigureResult> load() throws IOException {
        Reader reader;
        try {
            reader = Files.newBufferedReader(file, StandardCharsets.UTF_8);
        } catch (NoSuchFileException e) {
            return new ArrayList<>();
        }
        try (reader; CSVParser parser = CSVFormat.DEFAULT.parse(reader)) {
            List<CSVRecord> rows = parser.getRecords();
            if (rows.isEmpty() || !isHeader(rows.get(0))) {
                throw new IOException("Некорректный заголовок файла истории.");
            }
            List<FigureResult> results = new ArrayList<>();
            for (int i = 1; i < rows.size(); i++) {
                results.add(readResult(rows.get(i)));
            }
            return results;
        } catch (UncheckedIOException e) {
            throw e.getCause();
        }
    }

    private boolean isHeader(CSVRecord row) {
        return row.size() == 3 && row.get(0).equals("type")
                && row.get(1).equals("description") && row.get(2).equals("area");
    }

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

    public void save(List<FigureResult> results) throws IOException {
        Path temporary = Files.createTempFile(file.getParent(), "history-", ".tmp");
        try {
            try (Writer writer = Files.newBufferedWriter(temporary, StandardCharsets.UTF_8);
                 CSVPrinter printer = new CSVPrinter(writer, CSVFormat.DEFAULT)) {
                printer.printRecord("type", "description", "area");
                for (FigureResult result : results) {
                    printer.printRecord(result.type().name(), result.description(), result.area());
                }
            }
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
