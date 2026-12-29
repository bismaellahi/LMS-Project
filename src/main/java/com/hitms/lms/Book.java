package com.hitms.lms;

import java.time.LocalDate;

/** A book in the library and its current loan, if any. */
public class Book {
    private final String id;
    private final String title;
    private String borrowerId;
    private LocalDate dueDate;

    /**
     * Creates an available book.
     *
     * @param id    unique book ID
     * @param title book title
     */
    public Book(String id, String title) {
        this.id = id;
        this.title = title;
    }

    /** @return the book ID */
    public String getId() {
        return id;
    }

    /** @return the book title */
    public String getTitle() {
        return title;
    }

    /** @return the borrower's member ID, or {@code null} if available */
    public String getBorrowerId() {
        return borrowerId;
    }

    /** @return the due date, or {@code null} if available */
    public LocalDate getDueDate() {
        return dueDate;
    }

    /** @return {@code true} if the book is currently issued */
    public boolean isIssued() {
        return borrowerId != null;
    }

    void issueTo(String memberId, LocalDate due) {
        borrowerId = memberId;
        dueDate = due;
    }

    void markReturned() {
        borrowerId = null;
        dueDate = null;
    }
}
