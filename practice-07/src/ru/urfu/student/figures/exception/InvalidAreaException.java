package ru.urfu.student.figures.exception;

// Непроверяемое исключение для недопустимой площади.
public class InvalidAreaException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    // Передаёт текст ошибки базовому классу исключений.
    public InvalidAreaException(String message) {
        super(message);
    }
}
