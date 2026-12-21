import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;

class EntryTest {

    @Test
    void newEntryHasCorrectDetails() {
        Entry entry = new Entry(1, "Title", "Body");
        assertEquals(1, entry.getId());
        assertEquals("Title", entry.getTitle());
        assertEquals("Body", entry.getBody());
    }

    @Test
    void dateCreatedIsSetToNow() {
        LocalDateTime before = LocalDateTime.now();
        Entry entry = new Entry(1, "Title", "Body");
        LocalDateTime after = LocalDateTime.now();
        assertNotNull(entry.getDateCreated());
        assertFalse(entry.getDateCreated().isBefore(before));
        assertFalse(entry.getDateCreated().isAfter(after));
    }

    @Test
    void titleIsTrimmed() {
        Entry entry = new Entry(1, "  Title  ", "Body");
        assertEquals("Title", entry.getTitle());
    }

    @Test
    void bodyIsTrimmed() {
        Entry entry = new Entry(1, "Title", "  Body  ");
        assertEquals("Body", entry.getBody());
    }

    @Test
    void nullTitleIsRejected() {
        try {
            new Entry(1, null, "Body");
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void emptyTitleIsRejected() {
        try {
            new Entry(1, "", "Body");
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void blankTitleIsRejected() {
        try {
            new Entry(1, " ", "Body");
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void nullBodyIsRejected() {
        try {
            new Entry(1, "Title", null);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void emptyBodyIsRejected() {
        try {
            new Entry(1, "Title", "");
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void blankBodyIsRejected() {
        try {
            new Entry(1, "Title", " ");
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void updateChangesTitleAndBody() {
        Entry entry = new Entry(1, "Old title", "Old body");
        entry.update("New title", "New body");
        assertEquals("New title", entry.getTitle());
        assertEquals("New body", entry.getBody());
    }

    @Test
    void updateKeepsIdAndDateCreated() {
        Entry entry = new Entry(7, "Old title", "Old body");
        LocalDateTime created = entry.getDateCreated();
        entry.update("New title", "New body");
        assertEquals(7, entry.getId());
        assertEquals(created, entry.getDateCreated());
    }

    @Test
    void updateTrimsText() {
        Entry entry = new Entry(1, "Old", "Old");
        entry.update("  New title  ", "  New body  ");
        assertEquals("New title", entry.getTitle());
        assertEquals("New body", entry.getBody());
    }

    @Test
    void updateWithEmptyTitleIsRejected() {
        Entry entry = new Entry(1, "Old title", "Old body");
        try {
            entry.update("", "New body");
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void updateWithEmptyBodyIsRejected() {
        Entry entry = new Entry(1, "Old title", "Old body");
        try {
            entry.update("New title", "");
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void failedUpdateKeepsOldText() {
        Entry entry = new Entry(1, "Old title", "Old body");
        try {
            entry.update("New title", "");
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
        assertEquals("Old title", entry.getTitle());
        assertEquals("Old body", entry.getBody());
    }

    @Test
    void toStringShowsIdAndTitle() {
        Entry entry = new Entry(3, "My day", "Body");
        String text = entry.toString();
        assertTrue(text.contains("3"));
        assertTrue(text.contains("My day"));
    }

    @Test
    void emptyFieldExceptionKeepsItsMessage() {
        EmptyFieldException exception = new EmptyFieldException("Title cannot be empty");
        assertEquals("Title cannot be empty", exception.getMessage());
    }

    @Test
    void emptyFieldExceptionIsAnIllegalArgumentException() {
        EmptyFieldException exception = new EmptyFieldException("Title cannot be empty");
        assertTrue(exception instanceof IllegalArgumentException);
    }

    @Test
    void emptyFieldExceptionCanBeThrownAndCaught() {
        try {
            throw new EmptyFieldException("Title cannot be empty");
        } catch (EmptyFieldException e) {
            assertNotNull(e.getMessage());
        }
    }
}
