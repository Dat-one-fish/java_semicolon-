import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Diary {

    private final String ownerName;
    private final List<DiaryEntry> entries = new ArrayList<>();
    private int nextEntryId = 1;

    public Diary(String ownerName) {
        if (ownerName == null || ownerName.isBlank()) {
            throw new IllegalArgumentException("Owner name cannot be empty");
        }
        this.ownerName = ownerName.trim();
    }

    public String getOwnerName() {
        return ownerName;
    }

    public List<DiaryEntry> getEntries() {
        return List.copyOf(entries);
    }

    public DiaryEntry addEntry(LocalDate date, String title, String content) {
        DiaryEntry entry = new DiaryEntry(nextEntryId, date, title, content);
        entries.add(entry);
        nextEntryId++;
        return entry;
    }

    public DiaryEntry findEntry(int id) {
        for (DiaryEntry entry : entries) {
            if (entry.getId() == id) {
                return entry;
            }
        }
        throw new IllegalArgumentException("Entry not found: " + id);
    }

    public void editEntry(int id, String newTitle, String newContent) {
        DiaryEntry entry = findEntry(id);
        entry.edit(newTitle, newContent);
    }

    public void deleteEntry(int id) {
        DiaryEntry entry = findEntry(id);
        entries.remove(entry);
    }

    public List<DiaryEntry> getEntriesOnDate(LocalDate date) {
        List<DiaryEntry> found = new ArrayList<>();
        for (DiaryEntry entry : entries) {
            if (entry.getDate().equals(date)) {
                found.add(entry);
            }
        }
        return found;
    }

    public List<DiaryEntry> searchEntries(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            throw new IllegalArgumentException("Keyword cannot be empty");
        }
        String lowerKeyword = keyword.trim().toLowerCase();
        List<DiaryEntry> found = new ArrayList<>();
        for (DiaryEntry entry : entries) {
            boolean inTitle = entry.getTitle().toLowerCase().contains(lowerKeyword);
            boolean inContent = entry.getContent().toLowerCase().contains(lowerKeyword);
            if (inTitle || inContent) {
                found.add(entry);
            }
        }
        return found;
    }
}
