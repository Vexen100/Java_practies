package ru.urfu.student.figures.exception;

// непроверяемое исключение для недопустимой площади
public class InvalidAreaException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    // передача текста ошибки базовому классу исключений
    public InvalidAreaException(String message) {
        super(message);
    }
}
