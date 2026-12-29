package com.hitms.lms;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Manages members, books, loans and overdue notifications in memory. */
public class LibraryService {

    /** Number of days a book may be borrowed. */
    public static final int LOAN_DAYS = 14;

    private final Map<String, String> members = new HashMap<>();
    private final Map<String, Book> books = new LinkedHashMap<>();
    private final List<OverdueListener> listeners = new ArrayList<>();

    /**
     * Adds a member. An existing member with the same ID is replaced.
     *
     * @param id   the member ID
     * @param name the member name
     */
    public void addMember(String id, String name) {
        members.put(id, name);
    }

    /**
     * Finds a member's name by ID.
     *
     * @param memberId the ID to search for
     * @return the member name, or {@code null} if the ID is not found
     */
    public String findMemberById(String memberId) {
        return members.get(memberId);
    }

    /**
     * Adds a new book.
     *
     * @param id    unique book ID
     * @param title book title
     * @throws LibraryException if the ID is already used
     */
    public void addBook(String id, String title) throws LibraryException {
        if (books.containsKey(id)) {
            throw new LibraryException("Book ID already exists: " + id);
        }
        books.put(id, new Book(id, title));
    }

    /**
     * Issues a book to a member for {@link #LOAN_DAYS} days.
     *
     * @param bookId   the book to issue
     * @param memberId the borrowing member
     * @param today    the issue date
     * @return the due date
     * @throws LibraryException if the book or member is unknown, or the book is already issued
     */
    public LocalDate issueBook(String bookId, String memberId, LocalDate today) throws LibraryException {
        Book book = getBook(bookId);
        if (!members.containsKey(memberId)) {
            throw new LibraryException("Unknown member: " + memberId);
        }
        if (book.isIssued()) {
            throw new LibraryException("Book is already issued: " + bookId);
        }
        book.issueTo(memberId, today.plusDays(LOAN_DAYS));
        return book.getDueDate();
    }

    /**
     * Returns an issued book.
     *
     * @param bookId the book to return
     * @throws LibraryException if the book is unknown or not issued
     */
    public void returnBook(String bookId) throws LibraryException {
        Book book = getBook(bookId);
        if (!book.isIssued()) {
            throw new LibraryException("Book is not issued: " + bookId);
        }
        book.markReturned();
    }

    /**
     * Registers an observer for overdue books.
     *
     * @param listener the observer
     */
    public void addOverdueListener(OverdueListener listener) {
        listeners.add(listener);
    }

    /**
     * Notifies all observers about books whose due date is before today.
     *
     * @param today the date to check against
     * @return the number of overdue books
     */
    public int checkOverdue(LocalDate today) {
        int count = 0;
        for (Book book : books.values()) {
            if (book.isIssued() && book.getDueDate().isBefore(today)) {
                count++;
                for (OverdueListener listener : listeners) {
                    listener.onOverdue(book, members.get(book.getBorrowerId()));
                }
            }
        }
        return count;
    }

    private Book getBook(String bookId) throws LibraryException {
        Book book = books.get(bookId);
        if (book == null) {
            throw new LibraryException("Unknown book: " + bookId);
        }
        return book;
    }
}
