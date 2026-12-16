import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class DiariesTest {

    @Test
    void addedDiaryCanBeFound() {
        Diaries diaries = new Diaries();
        diaries.add("Aliyah", "1234");
        Diary diary = diaries.findByUsername("Aliyah");
        assertEquals("Aliyah", diary.getUsername());
    }

    @Test
    void findingTheSameUsernameGivesTheSameDiary() {
        Diaries diaries = new Diaries();
        diaries.add("Aliyah", "1234");
        assertSame(diaries.findByUsername("Aliyah"), diaries.findByUsername("Aliyah"));
    }

    @Test
    void newDiaryFromAddIsLocked() {
        Diaries diaries = new Diaries();
        diaries.add("Aliyah", "1234");
        assertTrue(diaries.findByUsername("Aliyah").isLocked());
    }

    @Test
    void foundDiaryWorksWithItsPassword() {
        Diaries diaries = new Diaries();
        diaries.add("Aliyah", "1234");
        Diary diary = diaries.findByUsername("Aliyah");
        diary.unlockDiary("1234");
        diary.createEntry("Title", "Body");
        assertEquals("Title", diary.findEntryById(1).getTitle());
    }

    @Test
    void severalDiariesCanBeAdded() {
        Diaries diaries = new Diaries();
        diaries.add("Aliyah", "1234");
        diaries.add("Deo", "5678");
        diaries.add("Priest", "abcd");
        assertEquals("Aliyah", diaries.findByUsername("Aliyah").getUsername());
        assertEquals("Deo", diaries.findByUsername("Deo").getUsername());
        assertEquals("Priest", diaries.findByUsername("Priest").getUsername());
    }

    @Test
    void differentUsersCanUseTheSamePassword() {
        Diaries diaries = new Diaries();
        diaries.add("Aliyah", "1234");
        diaries.add("Deo", "1234");
        assertNotSame(diaries.findByUsername("Aliyah"), diaries.findByUsername("Deo"));
    }

    @Test
    void diariesDoNotShareEntries() {
        Diaries diaries = new Diaries();
        diaries.add("Aliyah", "1234");
        diaries.add("Deo", "5678");
        Diary aliyahDiary = diaries.findByUsername("Aliyah");
        Diary deoDiary = diaries.findByUsername("Deo");
        aliyahDiary.unlockDiary("1234");
        deoDiary.unlockDiary("5678");
        aliyahDiary.createEntry("Title", "Body");
        assertEquals(1, aliyahDiary.getEntries().size());
        assertEquals(0, deoDiary.getEntries().size());
    }

    @Test
    void duplicateUsernameIsRejected() {
        Diaries diaries = new Diaries();
        diaries.add("Aliyah", "1234");
        assertThrows(IllegalArgumentException.class, () -> diaries.add("Aliyah", "9999"));
    }

    @Test
    void duplicateUsernameWithExtraSpacesIsRejected() {
        Diaries diaries = new Diaries();
        diaries.add("Aliyah", "1234");
        assertThrows(IllegalArgumentException.class, () -> diaries.add("  Aliyah  ", "9999"));
    }

    @Test
    void rejectedDuplicateKeepsTheOriginalPassword() {
        Diaries diaries = new Diaries();
        diaries.add("Aliyah", "1234");
        assertThrows(IllegalArgumentException.class, () -> diaries.add("Aliyah", "9999"));
        Diary diary = diaries.findByUsername("Aliyah");
        assertThrows(IllegalArgumentException.class, () -> diary.unlockDiary("9999"));
        diary.unlockDiary("1234");
        assertFalse(diary.isLocked());
    }

    @Test
    void usernamesAreCaseSensitive() {
        Diaries diaries = new Diaries();
        diaries.add("Aliyah", "1234");
        diaries.add("aliyah", "5678");
        assertNotSame(diaries.findByUsername("Aliyah"), diaries.findByUsername("aliyah"));
    }

    @Test
    void addWithEmptyUsernameIsRejected() {
        Diaries diaries = new Diaries();
        assertThrows(IllegalArgumentException.class, () -> diaries.add("", "1234"));
    }

    @Test
    void addWithEmptyPasswordIsRejected() {
        Diaries diaries = new Diaries();
        assertThrows(IllegalArgumentException.class, () -> diaries.add("Aliyah", ""));
    }

    @Test
    void rejectedAddDoesNotStoreADiary() {
        Diaries diaries = new Diaries();
        assertThrows(IllegalArgumentException.class, () -> diaries.add("Aliyah", ""));
        assertThrows(IllegalArgumentException.class, () -> diaries.findByUsername("Aliyah"));
    }

    @Test
    void findMissingUsernameIsRejected() {
        Diaries diaries = new Diaries();
        diaries.add("Aliyah", "1234");
        assertThrows(IllegalArgumentException.class, () -> diaries.findByUsername("Deo"));
    }

    @Test
    void findInEmptyDiariesIsRejected() {
        Diaries diaries = new Diaries();
        assertThrows(IllegalArgumentException.class, () -> diaries.findByUsername("Aliyah"));
    }

    @Test
    void findWithNullUsernameIsRejected() {
        Diaries diaries = new Diaries();
        diaries.add("Aliyah", "1234");
        assertThrows(IllegalArgumentException.class, () -> diaries.findByUsername(null));
    }

    @Test
    void deleteWithCorrectPasswordRemovesTheDiary() {
        Diaries diaries = new Diaries();
        diaries.add("Aliyah", "1234");
        diaries.delete("Aliyah", "1234");
        assertThrows(IllegalArgumentException.class, () -> diaries.findByUsername("Aliyah"));
    }

    @Test
    void deleteWithWrongPasswordKeepsTheDiary() {
        Diaries diaries = new Diaries();
        diaries.add("Aliyah", "1234");
        assertThrows(IllegalArgumentException.class, () -> diaries.delete("Aliyah", "0000"));
        assertEquals("Aliyah", diaries.findByUsername("Aliyah").getUsername());
    }

    @Test
    void deleteMissingDiaryIsRejected() {
        Diaries diaries = new Diaries();
        assertThrows(IllegalArgumentException.class, () -> diaries.delete("Aliyah", "1234"));
    }

    @Test
    void cannotDeleteTheSameDiaryTwice() {
        Diaries diaries = new Diaries();
        diaries.add("Aliyah", "1234");
        diaries.delete("Aliyah", "1234");
        assertThrows(IllegalArgumentException.class, () -> diaries.delete("Aliyah", "1234"));
    }

    @Test
    void deleteKeepsTheOtherDiaries() {
        Diaries diaries = new Diaries();
        diaries.add("Aliyah", "1234");
        diaries.add("Deo", "5678");
        diaries.delete("Aliyah", "1234");
        assertEquals("Deo", diaries.findByUsername("Deo").getUsername());
    }

    @Test
    void usernameCanBeUsedAgainAfterDelete() {
        Diaries diaries = new Diaries();
        diaries.add("Aliyah", "1234");
        diaries.delete("Aliyah", "1234");
        diaries.add("Aliyah", "new-password");
        Diary diary = diaries.findByUsername("Aliyah");
        diary.unlockDiary("new-password");
        assertFalse(diary.isLocked());
    }

    @Test
    void recreatedDiaryStartsWithNoEntries() {
        Diaries diaries = new Diaries();
        diaries.add("Aliyah", "1234");
        Diary oldDiary = diaries.findByUsername("Aliyah");
        oldDiary.unlockDiary("1234");
        oldDiary.createEntry("Title", "Body");
        diaries.delete("Aliyah", "1234");
        diaries.add("Aliyah", "1234");
        Diary newDiary = diaries.findByUsername("Aliyah");
        newDiary.unlockDiary("1234");
        assertTrue(newDiary.getEntries().isEmpty());
    }
}
