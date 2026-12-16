import java.util.ArrayList;
import java.util.List;

public class Diaries {

    private final List<Diary> diaries = new ArrayList<>();

    public void add(String username, String password) {
        Diary newDiary = new Diary(username, password);
        for (Diary diary : diaries) {
            if (diary.getUsername().equals(newDiary.getUsername())) {
                throw new IllegalArgumentException("Username already taken: " + username);
            }
        }
        diaries.add(newDiary);
    }

    public Diary findByUsername(String username) {
        for (Diary diary : diaries) {
            if (diary.getUsername().equals(username)) {
                return diary;
            }
        }
        throw new IllegalArgumentException("No diary found for username: " + username);
    }

    public void delete(String username, String password) {
        Diary diary = findByUsername(username);
        diary.unlockDiary(password);
        diaries.remove(diary);
    }
}
