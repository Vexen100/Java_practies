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
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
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
        // первая строка файла содержит названия столбцов
        CSVFormat format = CSVFormat.DEFAULT.builder()
                .setHeader()
                .setSkipHeaderRecord(true)
                .build();
        try (Reader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8);
             CSVParser parser = format.parse(reader)) {
            if (!parser.getHeaderNames().equals(List.of("type", "description", "area"))) {
                throw new IOException("Некорректный заголовок файла истории.");
            }
            List<FigureResult> results = new ArrayList<>();
            // чтение записей по одной
            for (CSVRecord row : parser) {
                results.add(readResult(row));
            }
            return results;
        } catch (NoSuchFileException e) {
            return new ArrayList<>();
        } catch (UncheckedIOException e) {
            throw e.getCause();
        } catch (IllegalArgumentException e) {
            throw new IOException("Некорректный заголовок файла истории.", e);
        }
    }

    // преобразование строки CSV в запись результата с проверкой
    private FigureResult readResult(CSVRecord row) throws IOException {
        if (row.size() != 3) {
            throw new IOException("Неверное количество полей в записи " + row.getRecordNumber());
        }
        try {
            FigureType type = FigureType.valueOf(row.get("type"));
            double area = Double.parseDouble(row.get("area"));
            return new FigureResult(type, row.get("description"), area);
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
            // замена истории после успешной записи
            Files.move(temporary, file, StandardCopyOption.REPLACE_EXISTING);
        } finally {
            Files.deleteIfExists(temporary);
        }
    }
}
