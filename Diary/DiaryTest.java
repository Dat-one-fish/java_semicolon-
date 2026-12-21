import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.Test;

class DiaryTest {

    @Test
    void newDiaryHasUsername() {
        Diary diary = new Diary("Aliyah", "1234");
        assertEquals("Aliyah", diary.getUsername());
    }

    @Test
    void usernameIsTrimmed() {
        Diary diary = new Diary("  Aliyah  ", "1234");
        assertEquals("Aliyah", diary.getUsername());
    }

    @Test
    void newDiaryIsLocked() {
        Diary diary = new Diary("Aliyah", "1234");
        assertTrue(diary.isLocked());
    }

    @Test
    void nullUsernameIsRejected() {
        try {
            new Diary(null, "1234");
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void emptyUsernameIsRejected() {
        try {
            new Diary("", "1234");
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void blankUsernameIsRejected() {
        try {
            new Diary(" ", "1234");
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void nullPasswordIsRejected() {
        try {
            new Diary("Aliyah", null);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void emptyPasswordIsRejected() {
        try {
            new Diary("Aliyah", "");
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void blankPasswordIsRejected() {
        try {
            new Diary("Aliyah", " ");
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void correctPasswordUnlocksDiary() {
        Diary diary = new Diary("Aliyah", "1234");
        diary.unlockDiary("1234");
        assertFalse(diary.isLocked());
    }

    @Test
    void wrongPasswordIsRejectedAndDiaryStaysLocked() {
        Diary diary = new Diary("Aliyah", "1234");
        try {
            diary.unlockDiary("0000");
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
        assertTrue(diary.isLocked());
    }

    @Test
    void nullPasswordCannotUnlockDiary() {
        Diary diary = new Diary("Aliyah", "1234");
        try {
            diary.unlockDiary(null);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
        assertTrue(diary.isLocked());
    }

    @Test
    void passwordIsCaseSensitive() {
        Diary diary = new Diary("Aliyah", "Secret");
        try {
            diary.unlockDiary("secret");
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
        assertTrue(diary.isLocked());
    }

    @Test
    void lockDiaryLocksAnUnlockedDiary() {
        Diary diary = new Diary("Aliyah", "1234");
        diary.unlockDiary("1234");
        diary.lockDiary();
        assertTrue(diary.isLocked());
    }

    @Test
    void lockingALockedDiaryKeepsItLocked() {
        Diary diary = new Diary("Aliyah", "1234");
        diary.lockDiary();
        assertTrue(diary.isLocked());
    }

    @Test
    void diaryCanBeUnlockedAgainAfterLocking() {
        Diary diary = new Diary("Aliyah", "1234");
        diary.unlockDiary("1234");
        diary.lockDiary();
        diary.unlockDiary("1234");
        assertFalse(diary.isLocked());
    }

    @Test
    void createEntryOnLockedDiaryIsRejected() {
        Diary diary = new Diary("Aliyah", "1234");
        try {
            diary.createEntry("Title", "Body");
            fail("Expected IllegalStateException");
        } catch (IllegalStateException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void findEntryOnLockedDiaryIsRejected() {
        Diary diary = new Diary("Aliyah", "1234");
        diary.unlockDiary("1234");
        diary.createEntry("Title", "Body");
        diary.lockDiary();
        try {
            diary.findEntryById(1);
            fail("Expected IllegalStateException");
        } catch (IllegalStateException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void updateEntryOnLockedDiaryIsRejected() {
        Diary diary = new Diary("Aliyah", "1234");
        diary.unlockDiary("1234");
        diary.createEntry("Title", "Body");
        diary.lockDiary();
        try {
            diary.updateEntry(1, "New", "New");
            fail("Expected IllegalStateException");
        } catch (IllegalStateException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void deleteEntryOnLockedDiaryIsRejected() {
        Diary diary = new Diary("Aliyah", "1234");
        diary.unlockDiary("1234");
        diary.createEntry("Title", "Body");
        diary.lockDiary();
        try {
            diary.deleteEntry(1);
            fail("Expected IllegalStateException");
        } catch (IllegalStateException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void getEntriesOnLockedDiaryIsRejected() {
        Diary diary = new Diary("Aliyah", "1234");
        try {
            diary.getEntries();
            fail("Expected IllegalStateException");
        } catch (IllegalStateException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void entriesSurviveLockingAndUnlocking() {
        Diary diary = new Diary("Aliyah", "1234");
        diary.unlockDiary("1234");
        diary.createEntry("Title", "Body");
        diary.lockDiary();
        diary.unlockDiary("1234");
        assertEquals("Title", diary.findEntryById(1).getTitle());
    }

    @Test
    void newDiaryHasNoEntries() {
        Diary diary = new Diary("Aliyah", "1234");
        diary.unlockDiary("1234");
        assertTrue(diary.getEntries().isEmpty());
    }

    @Test
    void createEntryStoresTitleAndBody() {
        Diary diary = new Diary("Aliyah", "1234");
        diary.unlockDiary("1234");
        diary.createEntry("My day", "It was good");
        Entry entry = diary.findEntryById(1);
        assertEquals("My day", entry.getTitle());
        assertEquals("It was good", entry.getBody());
    }

    @Test
    void firstEntryIdIs1() {
        Diary diary = new Diary("Aliyah", "1234");
        diary.unlockDiary("1234");
        diary.createEntry("Title", "Body");
        assertEquals(1, diary.getEntries().get(0).getId());
    }

    @Test
    void entryIdsGoUpByOne() {
        Diary diary = new Diary("Aliyah", "1234");
        diary.unlockDiary("1234");
        diary.createEntry("One", "Body");
        diary.createEntry("Two", "Body");
        diary.createEntry("Three", "Body");
        assertEquals("Three", diary.findEntryById(3).getTitle());
    }

    @Test
    void createdEntriesAreInTheList() {
        Diary diary = new Diary("Aliyah", "1234");
        diary.unlockDiary("1234");
        diary.createEntry("One", "Body");
        diary.createEntry("Two", "Body");
        List<Entry> entries = diary.getEntries();
        assertEquals(2, entries.size());
        assertEquals("One", entries.get(0).getTitle());
        assertEquals("Two", entries.get(1).getTitle());
    }

    @Test
    void entryWithEmptyTitleIsNotCreated() {
        Diary diary = new Diary("Aliyah", "1234");
        diary.unlockDiary("1234");
        try {
            diary.createEntry("", "Body");
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
        assertEquals(0, diary.getEntries().size());
    }

    @Test
    void entryWithEmptyBodyIsNotCreated() {
        Diary diary = new Diary("Aliyah", "1234");
        diary.unlockDiary("1234");
        try {
            diary.createEntry("Title", "");
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
        assertEquals(0, diary.getEntries().size());
    }

    @Test
    void failedCreateDoesNotUseUpAnId() {
        Diary diary = new Diary("Aliyah", "1234");
        diary.unlockDiary("1234");
        try {
            diary.createEntry("", "Body");
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
        diary.createEntry("Title", "Body");
        assertEquals(1, diary.getEntries().get(0).getId());
    }

    @Test
    void entryListCannotBeChangedFromOutside() {
        Diary diary = new Diary("Aliyah", "1234");
        diary.unlockDiary("1234");
        diary.createEntry("Title", "Body");
        List<Entry> entries = diary.getEntries();
        try {
            entries.clear();
            fail("Expected UnsupportedOperationException");
        } catch (UnsupportedOperationException e) {
            assertNotNull(e);
        }
        assertEquals(1, diary.getEntries().size());
    }

    @Test
    void findEntryByIdReturnsTheRightEntry() {
        Diary diary = new Diary("Aliyah", "1234");
        diary.unlockDiary("1234");
        diary.createEntry("One", "First");
        diary.createEntry("Two", "Second");
        assertEquals("One", diary.findEntryById(1).getTitle());
        assertEquals("Two", diary.findEntryById(2).getTitle());
    }

    @Test
    void findMissingEntryIsRejected() {
        Diary diary = new Diary("Aliyah", "1234");
        diary.unlockDiary("1234");
        diary.createEntry("Title", "Body");
        try {
            diary.findEntryById(99);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void findEntryInEmptyDiaryIsRejected() {
        Diary diary = new Diary("Aliyah", "1234");
        diary.unlockDiary("1234");
        try {
            diary.findEntryById(1);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void findEntryWithZeroOrNegativeIdIsRejected() {
        Diary diary = new Diary("Aliyah", "1234");
        diary.unlockDiary("1234");
        diary.createEntry("Title", "Body");
        try {
            diary.findEntryById(0);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
        try {
            diary.findEntryById(-1);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void updateEntryChangesTitleAndBody() {
        Diary diary = new Diary("Aliyah", "1234");
        diary.unlockDiary("1234");
        diary.createEntry("Old title", "Old body");
        diary.updateEntry(1, "New title", "New body");
        assertEquals("New title", diary.findEntryById(1).getTitle());
        assertEquals("New body", diary.findEntryById(1).getBody());
    }

    @Test
    void updateEntryOnlyChangesThatEntry() {
        Diary diary = new Diary("Aliyah", "1234");
        diary.unlockDiary("1234");
        diary.createEntry("One", "First");
        diary.createEntry("Two", "Second");
        diary.updateEntry(1, "Changed", "Changed");
        assertEquals("Two", diary.findEntryById(2).getTitle());
        assertEquals("Second", diary.findEntryById(2).getBody());
    }

    @Test
    void updateEntryKeepsIdAndDateCreated() {
        Diary diary = new Diary("Aliyah", "1234");
        diary.unlockDiary("1234");
        diary.createEntry("Old title", "Old body");
        Entry before = diary.findEntryById(1);
        java.time.LocalDateTime created = before.getDateCreated();
        diary.updateEntry(1, "New title", "New body");
        assertEquals(1, diary.findEntryById(1).getId());
        assertEquals(created, diary.findEntryById(1).getDateCreated());
    }

    @Test
    void updateMissingEntryIsRejected() {
        Diary diary = new Diary("Aliyah", "1234");
        diary.unlockDiary("1234");
        try {
            diary.updateEntry(99, "Title", "Body");
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void updateWithEmptyTitleKeepsOldText() {
        Diary diary = new Diary("Aliyah", "1234");
        diary.unlockDiary("1234");
        diary.createEntry("Old title", "Old body");
        try {
            diary.updateEntry(1, "", "New body");
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
        assertEquals("Old title", diary.findEntryById(1).getTitle());
        assertEquals("Old body", diary.findEntryById(1).getBody());
    }

    @Test
    void updateWithEmptyBodyKeepsOldText() {
        Diary diary = new Diary("Aliyah", "1234");
        diary.unlockDiary("1234");
        diary.createEntry("Old title", "Old body");
        try {
            diary.updateEntry(1, "New title", "");
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
        assertEquals("Old title", diary.findEntryById(1).getTitle());
        assertEquals("Old body", diary.findEntryById(1).getBody());
    }

    @Test
    void deleteEntryRemovesIt() {
        Diary diary = new Diary("Aliyah", "1234");
        diary.unlockDiary("1234");
        diary.createEntry("Title", "Body");
        diary.deleteEntry(1);
        assertEquals(0, diary.getEntries().size());
        try {
            diary.findEntryById(1);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void deleteEntryKeepsTheOthers() {
        Diary diary = new Diary("Aliyah", "1234");
        diary.unlockDiary("1234");
        diary.createEntry("One", "Body");
        diary.createEntry("Two", "Body");
        diary.deleteEntry(1);
        assertEquals(1, diary.getEntries().size());
        assertEquals("Two", diary.findEntryById(2).getTitle());
    }

    @Test
    void deleteMissingEntryIsRejected() {
        Diary diary = new Diary("Aliyah", "1234");
        diary.unlockDiary("1234");
        try {
            diary.deleteEntry(99);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void cannotDeleteTheSameEntryTwice() {
        Diary diary = new Diary("Aliyah", "1234");
        diary.unlockDiary("1234");
        diary.createEntry("Title", "Body");
        diary.deleteEntry(1);
        try {
            diary.deleteEntry(1);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void deletedIdIsNotReused() {
        Diary diary = new Diary("Aliyah", "1234");
        diary.unlockDiary("1234");
        diary.createEntry("One", "Body");
        diary.deleteEntry(1);
        diary.createEntry("Two", "Body");
        assertEquals(2, diary.getEntries().get(0).getId());
    }

    @Test
    void twoDiariesDoNotShareEntries() {
        Diary aliyahDiary = new Diary("Aliyah", "1234");
        Diary deoDiary = new Diary("Deo", "5678");
        aliyahDiary.unlockDiary("1234");
        deoDiary.unlockDiary("5678");
        aliyahDiary.createEntry("Title", "Body");
        assertEquals(1, aliyahDiary.getEntries().size());
        assertEquals(0, deoDiary.getEntries().size());
    }

    @Test
    void unlockingOneDiaryDoesNotUnlockAnother() {
        Diary aliyahDiary = new Diary("Aliyah", "1234");
        Diary deoDiary = new Diary("Deo", "5678");
        aliyahDiary.unlockDiary("1234");
        assertFalse(aliyahDiary.isLocked());
        assertTrue(deoDiary.isLocked());
    }

    @Test
    void wrongPasswordExceptionKeepsItsMessage() {
        WrongPasswordException exception = new WrongPasswordException("Wrong password");
        assertEquals("Wrong password", exception.getMessage());
    }

    @Test
    void wrongPasswordExceptionIsAnIllegalArgumentException() {
        WrongPasswordException exception = new WrongPasswordException("Wrong password");
        assertTrue(exception instanceof IllegalArgumentException);
    }

    @Test
    void wrongPasswordExceptionCanBeThrownAndCaught() {
        try {
            throw new WrongPasswordException("Wrong password");
        } catch (WrongPasswordException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void entryNotFoundExceptionKeepsItsMessage() {
        EntryNotFoundException exception = new EntryNotFoundException("Entry not found: 99");
        assertEquals("Entry not found: 99", exception.getMessage());
    }

    @Test
    void entryNotFoundExceptionIsAnIllegalArgumentException() {
        EntryNotFoundException exception = new EntryNotFoundException("Entry not found: 99");
        assertTrue(exception instanceof IllegalArgumentException);
    }

    @Test
    void entryNotFoundExceptionCanBeThrownAndCaught() {
        try {
            throw new EntryNotFoundException("Entry not found: 99");
        } catch (EntryNotFoundException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void diaryLockedExceptionKeepsItsMessage() {
        DiaryLockedException exception = new DiaryLockedException("The diary is locked. Unlock it first");
        assertEquals("The diary is locked. Unlock it first", exception.getMessage());
    }

    @Test
    void diaryLockedExceptionIsAnIllegalStateException() {
        DiaryLockedException exception = new DiaryLockedException("The diary is locked. Unlock it first");
        assertTrue(exception instanceof IllegalStateException);
    }

    @Test
    void diaryLockedExceptionCanBeThrownAndCaught() {
        try {
            throw new DiaryLockedException("The diary is locked. Unlock it first");
        } catch (DiaryLockedException e) {
            assertNotNull(e.getMessage());
        }
    }
}
