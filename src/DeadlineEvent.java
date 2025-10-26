import java.time.LocalDateTime;
import java.util.Objects;

/**
 * One deadline event: what changed and when.
 * Immutable: values do not change after creation.
 */
public final class DeadlineEvent {
    public enum Type { CREATED, UPDATED, REMOVED }

    private final String courseName;
    private final String assignmentName;
    private final LocalDateTime dueAt;
    private final Type type;
    private final LocalDateTime publishedAt;

    public DeadlineEvent(String courseName,
                         String assignmentName,
                         LocalDateTime dueAt,
                         Type type,
                         LocalDateTime publishedAt) {
        this.courseName = Objects.requireNonNull(courseName, "courseName");
        this.assignmentName = Objects.requireNonNull(assignmentName, "assignmentName");
        this.dueAt = Objects.requireNonNull(dueAt, "dueAt");
        this.type = Objects.requireNonNull(type, "type");
        this.publishedAt = Objects.requireNonNull(publishedAt, "publishedAt");
    }

    public String courseName() { return courseName; }
    public String assignmentName() { return assignmentName; }
    public LocalDateTime dueAt() { return dueAt; }
    public Type type() { return type; }
    public LocalDateTime publishedAt() { return publishedAt; }

    @Override
    public String toString() {
        return "DeadlineEvent{" +
                "course='" + courseName + '\'' +
                ", assignment='" + assignmentName + '\'' +
                ", dueAt=" + dueAt +
                ", type=" + type +
                ", publishedAt=" + publishedAt +
                '}';
    }
}
