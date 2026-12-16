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
        assertThrows(IllegalArgumentException.class, () -> new Entry(1, null, "Body"));
    }

    @Test
    void emptyTitleIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Entry(1, "", "Body"));
    }

    @Test
    void blankTitleIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Entry(1, "   ", "Body"));
    }

    @Test
    void nullBodyIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Entry(1, "Title", null));
    }

    @Test
    void emptyBodyIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Entry(1, "Title", ""));
    }

    @Test
    void blankBodyIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Entry(1, "Title", "   "));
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
        assertThrows(IllegalArgumentException.class, () -> entry.update("", "New body"));
    }

    @Test
    void updateWithEmptyBodyIsRejected() {
        Entry entry = new Entry(1, "Old title", "Old body");
        assertThrows(IllegalArgumentException.class, () -> entry.update("New title", ""));
    }

    @Test
    void failedUpdateKeepsOldText() {
        Entry entry = new Entry(1, "Old title", "Old body");
        assertThrows(IllegalArgumentException.class, () -> entry.update("New title", ""));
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
}
