import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;

class
DiaryEntryTest {

    @Test
    void newEntryHasCorrectDetails() {
        LocalDate date = LocalDate.of(2026, 12, 15);
        DiaryEntry entry = new DiaryEntry(1, date, "Title", "Content");
        assertEquals(1, entry.getId());
        assertEquals(date, entry.getDate());
        assertEquals("Title", entry.getTitle());
        assertEquals("Content", entry.getContent());
    }

    @Test
    void titleIsTrimmed() {
        DiaryEntry entry = new DiaryEntry(1, LocalDate.now(), "  Title  ", "Content");
        assertEquals("Title", entry.getTitle());
    }

    @Test
    void contentIsTrimmed() {
        DiaryEntry entry = new DiaryEntry(1, LocalDate.now(), "Title", "  Content  ");
        assertEquals("Content", entry.getContent());
    }

    @Test
    void nullDateIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new DiaryEntry(1, null, "Title", "Content"));
    }

    @Test
    void nullTitleIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new DiaryEntry(1, LocalDate.now(), null, "Content"));
    }

    @Test
    void emptyTitleIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new DiaryEntry(1, LocalDate.now(), "", "Content"));
    }

    @Test
    void blankTitleIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new DiaryEntry(1, LocalDate.now(), "   ", "Content"));
    }

    @Test
    void nullContentIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new DiaryEntry(1, LocalDate.now(), "Title", null));
    }

    @Test
    void emptyContentIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new DiaryEntry(1, LocalDate.now(), "Title", ""));
    }

    @Test
    void blankContentIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new DiaryEntry(1, LocalDate.now(), "Title", "   "));
    }

    @Test
    void editChangesTitleAndContent() {
        DiaryEntry entry = new DiaryEntry(1, LocalDate.now(), "Old title", "Old content");
        entry.edit("New title", "New content");
        assertEquals("New title", entry.getTitle());
        assertEquals("New content", entry.getContent());
    }

    @Test
    void editDoesNotChangeIdOrDate() {
        LocalDate date = LocalDate.of(2026, 1, 1);
        DiaryEntry entry = new DiaryEntry(5, date, "Old title", "Old content");
        entry.edit("New title", "New content");
        assertEquals(5, entry.getId());
        assertEquals(date, entry.getDate());
    }

    @Test
    void editTrimsText() {
        DiaryEntry entry = new DiaryEntry(1, LocalDate.now(), "Old", "Old");
        entry.edit("  New title  ", "  New content  ");
        assertEquals("New title", entry.getTitle());
        assertEquals("New content", entry.getContent());
    }

    @Test
    void editWithEmptyTitleIsRejected() {
        DiaryEntry entry = new DiaryEntry(1, LocalDate.now(), "Old title", "Old content");
        assertThrows(IllegalArgumentException.class, () -> entry.edit("", "New content"));
    }

    @Test
    void editWithEmptyContentIsRejected() {
        DiaryEntry entry = new DiaryEntry(1, LocalDate.now(), "Old title", "Old content");
        assertThrows(IllegalArgumentException.class, () -> entry.edit("New title", ""));
    }

    @Test
    void failedEditKeepsOldText() {
        DiaryEntry entry = new DiaryEntry(1, LocalDate.now(), "Old title", "Old content");
        assertThrows(IllegalArgumentException.class, () -> entry.edit("New title", ""));
        assertEquals("Old title", entry.getTitle());
        assertEquals("Old content", entry.getContent());
    }

    @Test
    void toStringShowsIdDateAndTitle() {
        DiaryEntry entry = new DiaryEntry(3, LocalDate.of(2026, 12, 15), "My day", "Content");
        String text = entry.toString();
        assertTrue(text.contains("3"));
        assertTrue(text.contains("2026-12-15"));
        assertTrue(text.contains("My day"));
    }
}
