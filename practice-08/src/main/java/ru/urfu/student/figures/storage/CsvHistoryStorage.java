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

// чтение и сохранение истории участков в CSV-файле
public class CsvHistoryStorage {
    private final Path file;

    // сохранение абсолютного пути к файлу истории
    public CsvHistoryStorage(Path file) {
        this.file = file.toAbsolutePath();
    }

    // загрузка истории из CSV, пустая история при отсутствии файла
    public List<FigureResult> load() throws IOException {
        try (Reader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8);
             CSVParser parser = CSVFormat.DEFAULT.parse(reader)) {
            // чтение записей по одной без промежуточного списка строк файла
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

    // проверка названий и количества столбцов CSV
    private boolean isHeader(CSVRecord row) {
        return row.size() == 3 && row.get(0).equals("type")
                && row.get(1).equals("description") && row.get(2).equals("area");
    }

    // преобразование строки CSV в запись результата с проверкой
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

    // запись истории во временный файл, замена основного после успешной записи
    public void save(List<FigureResult> results) throws IOException {
        // создание временного файла рядом с основным для безопасной замены
        Path temporary = Files.createTempFile(file.getParent(), "history-", ".tmp");
        try {
            try (CSVPrinter printer = CSVFormat.DEFAULT.print(temporary, StandardCharsets.UTF_8)) {
                printer.printRecord("type", "description", "area");
                for (FigureResult result : results) {
                    printer.printRecord(result.type().name(), result.description(), result.area());
                }
            }
            // атомарная замена файла при поддержке файловой системой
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
