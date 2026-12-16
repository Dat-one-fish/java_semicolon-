import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Test;

class DiaryTest {

    @Test
    void diaryHasOwnerName() {
        Diary diary = new Diary("Aliyah");
        assertEquals("Aliyah", diary.getOwnerName());
    }

    @Test
    void ownerNameIsTrimmed() {
        Diary diary = new Diary("  Aliyah  ");
        assertEquals("Aliyah", diary.getOwnerName());
    }

    @Test
    void newDiaryHasNoEntries() {
        Diary diary = new Diary("Aliyah");
        assertTrue(diary.getEntries().isEmpty());
    }

    @Test
    void nullOwnerNameIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Diary(null));
    }

    @Test
    void emptyOwnerNameIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Diary(""));
    }

    @Test
    void blankOwnerNameIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Diary("   "));
    }

    @Test
    void addEntryReturnsTheEntry() {
        Diary diary = new Diary("Aliyah");
        LocalDate date = LocalDate.of(2026, 12, 15);
        DiaryEntry entry = diary.addEntry(date, "Title", "Content");
        assertEquals(date, entry.getDate());
        assertEquals("Title", entry.getTitle());
        assertEquals("Content", entry.getContent());
    }

    @Test
    void firstEntryIdIs1() {
        Diary diary = new Diary("Aliyah");
        DiaryEntry entry = diary.addEntry(LocalDate.now(), "Title", "Content");
        assertEquals(1, entry.getId());
    }

    @Test
    void entryIdsGoUpByOne() {
        Diary diary = new Diary("Aliyah");
        diary.addEntry(LocalDate.now(), "One", "Content");
        DiaryEntry second = diary.addEntry(LocalDate.now(), "Two", "Content");
        assertEquals(2, second.getId());
    }

    @Test
    void addedEntriesAreInTheList() {
        Diary diary = new Diary("Aliyah");
        DiaryEntry first = diary.addEntry(LocalDate.now(), "One", "Content");
        DiaryEntry second = diary.addEntry(LocalDate.now(), "Two", "Content");
        List<DiaryEntry> entries = diary.getEntries();
        assertEquals(2, entries.size());
        assertSame(first, entries.get(0));
        assertSame(second, entries.get(1));
    }

    @Test
    void twoEntriesCanShareADate() {
        Diary diary = new Diary("Aliyah");
        LocalDate date = LocalDate.of(2026, 12, 15);
        diary.addEntry(date, "Morning", "Content");
        diary.addEntry(date, "Evening", "Content");
        assertEquals(2, diary.getEntries().size());
    }

    @Test
    void invalidEntryIsNotAdded() {
        Diary diary = new Diary("Aliyah");
        assertThrows(IllegalArgumentException.class,
                () -> diary.addEntry(LocalDate.now(), "", "Content"));
        assertEquals(0, diary.getEntries().size());
    }

    @Test
    void failedAddDoesNotUseUpAnId() {
        Diary diary = new Diary("Aliyah");
        assertThrows(IllegalArgumentException.class,
                () -> diary.addEntry(null, "Title", "Content"));
        DiaryEntry entry = diary.addEntry(LocalDate.now(), "Title", "Content");
        assertEquals(1, entry.getId());
    }

    @Test
    void entryListCannotBeChangedFromOutside() {
        Diary diary = new Diary("Aliyah");
        diary.addEntry(LocalDate.now(), "Title", "Content");
        List<DiaryEntry> entries = diary.getEntries();
        assertThrows(UnsupportedOperationException.class, entries::clear);
        assertEquals(1, diary.getEntries().size());
    }

    @Test
    void findEntryReturnsTheRightEntry() {
        Diary diary = new Diary("Aliyah");
        DiaryEntry first = diary.addEntry(LocalDate.now(), "One", "Content");
        DiaryEntry second = diary.addEntry(LocalDate.now(), "Two", "Content");
        assertSame(first, diary.findEntry(1));
        assertSame(second, diary.findEntry(2));
    }

    @Test
    void findMissingEntryIsRejected() {
        Diary diary = new Diary("Aliyah");
        diary.addEntry(LocalDate.now(), "Title", "Content");
        assertThrows(IllegalArgumentException.class, () -> diary.findEntry(99));
    }

    @Test
    void findEntryInEmptyDiaryIsRejected() {
        Diary diary = new Diary("Aliyah");
        assertThrows(IllegalArgumentException.class, () -> diary.findEntry(1));
    }

    @Test
    void editEntryChangesTheText() {
        Diary diary = new Diary("Aliyah");
        diary.addEntry(LocalDate.now(), "Old title", "Old content");
        diary.editEntry(1, "New title", "New content");
        assertEquals("New title", diary.findEntry(1).getTitle());
        assertEquals("New content", diary.findEntry(1).getContent());
    }

    @Test
    void editEntryOnlyChangesThatEntry() {
        Diary diary = new Diary("Aliyah");
        diary.addEntry(LocalDate.now(), "One", "First");
        diary.addEntry(LocalDate.now(), "Two", "Second");
        diary.editEntry(1, "Changed", "Changed");
        assertEquals("Two", diary.findEntry(2).getTitle());
        assertEquals("Second", diary.findEntry(2).getContent());
    }

    @Test
    void editMissingEntryIsRejected() {
        Diary diary = new Diary("Aliyah");
        assertThrows(IllegalArgumentException.class,
                () -> diary.editEntry(99, "Title", "Content"));
    }

    @Test
    void editWithEmptyTitleKeepsOldText() {
        Diary diary = new Diary("Aliyah");
        diary.addEntry(LocalDate.now(), "Old title", "Old content");
        assertThrows(IllegalArgumentException.class, () -> diary.editEntry(1, "", "New content"));
        assertEquals("Old title", diary.findEntry(1).getTitle());
        assertEquals("Old content", diary.findEntry(1).getContent());
    }

    @Test
    void deleteEntryRemovesIt() {
        Diary diary = new Diary("Aliyah");
        diary.addEntry(LocalDate.now(), "Title", "Content");
        diary.deleteEntry(1);
        assertEquals(0, diary.getEntries().size());
        assertThrows(IllegalArgumentException.class, () -> diary.findEntry(1));
    }

    @Test
    void deleteEntryKeepsTheOthers() {
        Diary diary = new Diary("Aliyah");
        DiaryEntry first = diary.addEntry(LocalDate.now(), "One", "Content");
        DiaryEntry second = diary.addEntry(LocalDate.now(), "Two", "Content");
        diary.deleteEntry(first.getId());
        assertEquals(1, diary.getEntries().size());
        assertSame(second, diary.findEntry(2));
    }

    @Test
    void deleteMissingEntryIsRejected() {
        Diary diary = new Diary("Aliyah");
        assertThrows(IllegalArgumentException.class, () -> diary.deleteEntry(99));
    }

    @Test
    void cannotDeleteTheSameEntryTwice() {
        Diary diary = new Diary("Aliyah");
        diary.addEntry(LocalDate.now(), "Title", "Content");
        diary.deleteEntry(1);
        assertThrows(IllegalArgumentException.class, () -> diary.deleteEntry(1));
    }

    @Test
    void deletedIdIsNotReused() {
        Diary diary = new Diary("Aliyah");
        diary.addEntry(LocalDate.now(), "One", "Content");
        diary.deleteEntry(1);
        DiaryEntry next = diary.addEntry(LocalDate.now(), "Two", "Content");
        assertEquals(2, next.getId());
    }

    @Test
    void getEntriesOnDateFindsMatchingEntries() {
        Diary diary = new Diary("Aliyah");
        LocalDate day = LocalDate.of(2026, 12, 15);
        DiaryEntry morning = diary.addEntry(day, "Morning", "Content");
        DiaryEntry evening = diary.addEntry(day, "Evening", "Content");
        diary.addEntry(LocalDate.of(2026, 12, 16), "Other day", "Content");
        List<DiaryEntry> found = diary.getEntriesOnDate(day);
        assertEquals(2, found.size());
        assertTrue(found.contains(morning));
        assertTrue(found.contains(evening));
    }

    @Test
    void getEntriesOnDateWithNoMatchReturnsEmptyList() {
        Diary diary = new Diary("Aliyah");
        diary.addEntry(LocalDate.of(2026, 12, 15), "Title", "Content");
        assertTrue(diary.getEntriesOnDate(LocalDate.of(2025, 1, 1)).isEmpty());
    }

    @Test
    void getEntriesOnDateInEmptyDiaryReturnsEmptyList() {
        Diary diary = new Diary("Aliyah");
        assertTrue(diary.getEntriesOnDate(LocalDate.now()).isEmpty());
    }

    @Test
    void searchFindsKeywordInTitle() {
        Diary diary = new Diary("Aliyah");
        DiaryEntry entry = diary.addEntry(LocalDate.now(), "Beach trip", "Sunny day");
        diary.addEntry(LocalDate.now(), "Work", "Meetings");
        List<DiaryEntry> found = diary.searchEntries("beach");
        assertEquals(1, found.size());
        assertSame(entry, found.get(0));
    }

    @Test
    void searchFindsKeywordInContent() {
        Diary diary = new Diary("Aliyah");
        DiaryEntry entry = diary.addEntry(LocalDate.now(), "Weekend", "Went for a long run");
        diary.addEntry(LocalDate.now(), "Work", "Meetings");
        List<DiaryEntry> found = diary.searchEntries("run");
        assertEquals(1, found.size());
        assertSame(entry, found.get(0));
    }

    @Test
    void searchIgnoresUpperAndLowerCase() {
        Diary diary = new Diary("Aliyah");
        diary.addEntry(LocalDate.now(), "BEACH Trip", "Sunny day");
        assertEquals(1, diary.searchEntries("beach").size());
        assertEquals(1, diary.searchEntries("BEACH").size());
    }

    @Test
    void searchFindsSeveralEntries() {
        Diary diary = new Diary("Aliyah");
        diary.addEntry(LocalDate.now(), "Rain", "It rained all day");
        diary.addEntry(LocalDate.now(), "More rain", "Still raining");
        diary.addEntry(LocalDate.now(), "Sun", "Clear sky");
        assertEquals(2, diary.searchEntries("rain").size());
    }

    @Test
    void searchWithNoMatchReturnsEmptyList() {
        Diary diary = new Diary("Aliyah");
        diary.addEntry(LocalDate.now(), "Title", "Content");
        assertTrue(diary.searchEntries("zebra").isEmpty());
    }

    @Test
    void searchTrimsTheKeyword() {
        Diary diary = new Diary("Aliyah");
        diary.addEntry(LocalDate.now(), "Beach trip", "Sunny day");
        assertEquals(1, diary.searchEntries("  beach  ").size());
    }

    @Test
    void searchSeesEditedText() {
        Diary diary = new Diary("Aliyah");
        diary.addEntry(LocalDate.now(), "Old title", "Old content");
        diary.editEntry(1, "New title", "Fresh content");
        assertTrue(diary.searchEntries("old").isEmpty());
        assertEquals(1, diary.searchEntries("fresh").size());
    }

    @Test
    void searchDoesNotFindDeletedEntries() {
        Diary diary = new Diary("Aliyah");
        diary.addEntry(LocalDate.now(), "Beach trip", "Sunny day");
        diary.deleteEntry(1);
        assertTrue(diary.searchEntries("beach").isEmpty());
    }

    @Test
    void searchWithNullKeywordIsRejected() {
        Diary diary = new Diary("Aliyah");
        assertThrows(IllegalArgumentException.class, () -> diary.searchEntries(null));
    }

    @Test
    void searchWithEmptyKeywordIsRejected() {
        Diary diary = new Diary("Aliyah");
        assertThrows(IllegalArgumentException.class, () -> diary.searchEntries(""));
    }

    @Test
    void searchWithBlankKeywordIsRejected() {
        Diary diary = new Diary("Aliyah");
        assertThrows(IllegalArgumentException.class, () -> diary.searchEntries("   "));
    }

    @Test
    void twoDiariesDoNotShareEntries() {
        Diary aliyahDiary = new Diary("Aliyah");
        Diary deoDiary = new Diary("Deo");
        aliyahDiary.addEntry(LocalDate.now(), "Title", "Content");
        assertEquals(1, aliyahDiary.getEntries().size());
        assertEquals(0, deoDiary.getEntries().size());
    }
}
