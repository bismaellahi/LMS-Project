package com.hitms.lms;

/** Thrown when a library operation is not allowed. */
public class LibraryException extends Exception {
    private static final long serialVersionUID = 1L;

    /**
     * Creates the exception.
     *
     * @param message reason the operation failed
     */
    public LibraryException(String message) {
        super(message);
    }
}
