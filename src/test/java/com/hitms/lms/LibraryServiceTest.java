package com.hitms.lms;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import java.time.LocalDate;
import org.junit.Before;
import org.junit.Test;

public class LibraryServiceTest {
    private final LocalDate day = LocalDate.of(2026, 1, 1);
    private LibraryService library;

    @Before
    public void setUp() throws LibraryException {
        library = new LibraryService();
        library.addMember("M1", "Bisma");
        library.addBook("B1", "Clean Code");
    }

    @Test
    public void findsMember() {
        assertEquals("Bisma", library.findMemberById("M1"));
        assertNull(library.findMemberById("X"));
    }

    @Test
    public void issueSetsDueDate() throws LibraryException {
        assertEquals(day.plusDays(14), library.issueBook("B1", "M1", day));
    }

    @Test(expected = LibraryException.class)
    public void cannotIssueTwice() throws LibraryException {
        library.issueBook("B1", "M1", day);
        library.issueBook("B1", "M1", day);
    }

    @Test
    public void returnedBookCanBeIssuedAgain() throws LibraryException {
        library.issueBook("B1", "M1", day);
        library.returnBook("B1");
        library.issueBook("B1", "M1", day);
    }

    @Test
    public void overdueOnlyAfterDueDate() throws LibraryException {
        library.issueBook("B1", "M1", day);
        assertEquals(0, library.checkOverdue(day.plusDays(14)));
        assertEquals(1, library.checkOverdue(day.plusDays(15)));
    }

    @Test(expected = LibraryException.class)
    public void duplicateBookRejected() throws LibraryException {
        library.addBook("B1", "Other");
    }
}
