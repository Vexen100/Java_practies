package ru.urfu.student.figures.exception;

public class InvalidAreaException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public InvalidAreaException(String message) {
        super(message);
    }
}
