import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Entry {

    private final int id;
    private String title;
    private String body;
    private final LocalDateTime dateCreated;

    public Entry(int id, String title, String body) {
        checkText(title, body);
        this.id = id;
        this.title = title.trim();
        this.body = body.trim();
        this.dateCreated = LocalDateTime.now();
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getBody() {
        return body;
    }

    public LocalDateTime getDateCreated() {
        return dateCreated;
    }

    public void update(String newTitle, String newBody) {
        checkText(newTitle, newBody);
        title = newTitle.trim();
        body = newBody.trim();
    }

    private void checkText(String title, String body) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title cannot be empty");
        }
        if (body == null || body.isBlank()) {
            throw new IllegalArgumentException("Body cannot be empty");
        }
    }

    @Override
    public String toString() {
        DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        return id + " | " + dateCreated.format(format) + " | " + title;
    }
}
