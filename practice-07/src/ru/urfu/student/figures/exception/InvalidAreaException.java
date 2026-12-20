package ru.urfu.student.figures.exception;

// непроверяемое исключение для недопустимой площади
public class InvalidAreaException extends RuntimeException {
    // передача текста ошибки базовому классу исключений
    public InvalidAreaException(String message) {
        super(message);
    }
}
