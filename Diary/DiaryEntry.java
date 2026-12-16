import java.time.LocalDate;

public class DiaryEntry {

    private final int id;
    private final LocalDate date;
    private String title;
    private String content;

    public DiaryEntry(int id, LocalDate date, String title, String content) {
        if (date == null) {
            throw new IllegalArgumentException("Date cannot be empty");
        }
        checkText(title, content);
        this.id = id;
        this.date = date;
        this.title = title.trim();
        this.content = content.trim();
    }

    public int getId() {
        return id;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    public void edit(String newTitle, String newContent) {
        checkText(newTitle, newContent);
        title = newTitle.trim();
        content = newContent.trim();
    }

    private void checkText(String title, String content) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title cannot be empty");
        }
        if (content == null || content.isBlank()) {
            throw new IllegalArgumentException("Content cannot be empty");
        }
    }

    @Override
    public String toString() {
        return id + " | " + date + " | " + title;
    }
}
