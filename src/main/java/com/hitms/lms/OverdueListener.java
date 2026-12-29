package com.hitms.lms;

/** Observer that is told about overdue books. */
public interface OverdueListener {
    /**
     * Called for each overdue book.
     *
     * @param book       the overdue book
     * @param memberName name of the borrower
     */
    void onOverdue(Book book, String memberName);
}
