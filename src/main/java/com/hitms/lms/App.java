package com.hitms.lms;

import java.time.LocalDate;

/** Entry point that demonstrates the Library Management System. */
public class App {

    /**
     * Runs the add, issue, return and overdue demonstration.
     *
     * @param args command-line arguments (not used)
     * @throws LibraryException if a demonstration step fails unexpectedly
     */
    public static void main(String[] args) throws LibraryException {
        LibraryService library = new LibraryService();
        library.addOverdueListener((book, name) -> System.out.println(
                "OVERDUE: \"" + book.getTitle() + "\" borrowed by " + name
                        + ", due " + book.getDueDate()));

        System.out.println("Library Management System");
        System.out.println("-------------------------");
        library.addMember("M1", "Bisma");
        library.addBook("B1", "Clean Code");
        System.out.println("Added member Bisma and book Clean Code");

        LocalDate today = LocalDate.now();
        System.out.println("Issued. Due date: " + library.issueBook("B1", "M1", today));
        try {
            library.issueBook("B1", "M1", today);
        } catch (LibraryException e) {
            System.out.println("Error handled: " + e.getMessage());
        }
        library.returnBook("B1");
        System.out.println("Returned Clean Code");

        // Simulate a loan made 20 days ago so that it is overdue today.
        library.issueBook("B1", "M1", today.minusDays(20));
        System.out.println("Overdue books: " + library.checkOverdue(today));
    }
}
