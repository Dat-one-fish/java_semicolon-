import java.util.ArrayList;
import java.util.List;

public class Diary {

    private final String username;
    private final String password;
    private boolean isLocked = true;
    private final List<Entry> entries = new ArrayList<>();
    private int nextEntryId = 1;

    public Diary(String username, String password) {
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("Username cannot be empty");
        }
        if (password == null || password.isBlank()) {
            throw new IllegalArgumentException("Password cannot be empty");
        }
        this.username = username.trim();
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public void unlockDiary(String password) {
        if (!this.password.equals(password)) {
            throw new IllegalArgumentException("Wrong password");
        }
        isLocked = false;
    }

    public void lockDiary() {
        isLocked = true;
    }

    public boolean isLocked() {
        return isLocked;
    }

    public void createEntry(String title, String body) {
        checkUnlocked();
        Entry entry = new Entry(nextEntryId, title, body);
        entries.add(entry);
        nextEntryId++;
    }

    public void deleteEntry(int id) {
        Entry entry = findEntryById(id);
        entries.remove(entry);
    }

    public Entry findEntryById(int id) {
        checkUnlocked();
        for (Entry entry : entries) {
            if (entry.getId() == id) {
                return entry;
            }
        }
        throw new IllegalArgumentException("Entry not found: " + id);
    }

    public void updateEntry(int id, String newTitle, String newBody) {
        Entry entry = findEntryById(id);
        entry.update(newTitle, newBody);
    }

    public List<Entry> getEntries() {
        checkUnlocked();
        return List.copyOf(entries);
    }

    private void checkUnlocked() {
        if (isLocked) {
            throw new IllegalStateException("The diary is locked. Unlock it first");
        }
    }
}
