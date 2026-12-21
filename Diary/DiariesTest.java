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
        try {
            diaries.add("Aliyah", "9999");
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void duplicateUsernameWithExtraSpacesIsRejected() {
        Diaries diaries = new Diaries();
        diaries.add("Aliyah", "1234");
        try {
            diaries.add(" Aliyah ", "9999");
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void rejectedDuplicateKeepsTheOriginalPassword() {
        Diaries diaries = new Diaries();
        diaries.add("Aliyah", "1234");
        try {
            diaries.add("Aliyah", "9999");
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
        Diary diary = diaries.findByUsername("Aliyah");
        try {
            diary.unlockDiary("9999");
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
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
        try {
            diaries.add("", "1234");
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void addWithEmptyPasswordIsRejected() {
        Diaries diaries = new Diaries();
        try {
            diaries.add("Aliyah", "");
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void rejectedAddDoesNotStoreADiary() {
        Diaries diaries = new Diaries();
        try {
            diaries.add("Aliyah", "");
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
        try {
            diaries.findByUsername("Aliyah");
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void findMissingUsernameIsRejected() {
        Diaries diaries = new Diaries();
        diaries.add("Aliyah", "1234");
        try {
            diaries.findByUsername("Deo");
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void findInEmptyDiariesIsRejected() {
        Diaries diaries = new Diaries();
        try {
            diaries.findByUsername("Aliyah");
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void findWithNullUsernameIsRejected() {
        Diaries diaries = new Diaries();
        diaries.add("Aliyah", "1234");
        try {
            diaries.findByUsername(null);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void deleteWithCorrectPasswordRemovesTheDiary() {
        Diaries diaries = new Diaries();
        diaries.add("Aliyah", "1234");
        diaries.delete("Aliyah", "1234");
        try {
            diaries.findByUsername("Aliyah");
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void deleteWithWrongPasswordKeepsTheDiary() {
        Diaries diaries = new Diaries();
        diaries.add("Aliyah", "1234");
        try {
            diaries.delete("Aliyah", "0000");
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
        assertEquals("Aliyah", diaries.findByUsername("Aliyah").getUsername());
    }

    @Test
    void deleteMissingDiaryIsRejected() {
        Diaries diaries = new Diaries();
        try {
            diaries.delete("Aliyah", "1234");
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void cannotDeleteTheSameDiaryTwice() {
        Diaries diaries = new Diaries();
        diaries.add("Aliyah", "1234");
        diaries.delete("Aliyah", "1234");
        try {
            diaries.delete("Aliyah", "1234");
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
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

    @Test
    void usernameTakenExceptionKeepsItsMessage() {
        UsernameTakenException exception = new UsernameTakenException("Username already taken: Aliyah");
        assertEquals("Username already taken: Aliyah", exception.getMessage());
    }

    @Test
    void usernameTakenExceptionIsAnIllegalArgumentException() {
        UsernameTakenException exception = new UsernameTakenException("Username already taken: Aliyah");
        assertTrue(exception instanceof IllegalArgumentException);
    }

    @Test
    void usernameTakenExceptionCanBeThrownAndCaught() {
        try {
            throw new UsernameTakenException("Username already taken: Aliyah");
        } catch (UsernameTakenException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void diaryNotFoundExceptionKeepsItsMessage() {
        DiaryNotFoundException exception = new DiaryNotFoundException("No diary found for username: Deo");
        assertEquals("No diary found for username: Deo", exception.getMessage());
    }

    @Test
    void diaryNotFoundExceptionIsAnIllegalArgumentException() {
        DiaryNotFoundException exception = new DiaryNotFoundException("No diary found for username: Deo");
        assertTrue(exception instanceof IllegalArgumentException);
    }

    @Test
    void diaryNotFoundExceptionCanBeThrownAndCaught() {
        try {
            throw new DiaryNotFoundException("No diary found for username: Deo");
        } catch (DiaryNotFoundException e) {
            assertNotNull(e.getMessage());
        }
    }
}
