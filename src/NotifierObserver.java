import java.util.concurrent.atomic.AtomicInteger;
import java.util.Objects;

/**
 * Simple observer that can act as: mobile push, email, or dashboard.
 * Also keeps a small counter of handled events.
 */
public class NotifierObserver implements DeadlineObserver {

    public enum Channel { MOBILE_PUSH, EMAIL, DASHBOARD }

    private final String id;          // user id / email / widget id
    private final Channel channel;
    private final AtomicInteger handledCount = new AtomicInteger(0);

    public NotifierObserver(String id, Channel channel) {
        this.id = Objects.requireNonNull(id, "id");
        this.channel = Objects.requireNonNull(channel, "channel");
    }

    /** Print a short message. In real life, send push/email or update UI. */
    @Override
    public void onDeadlineEvent(DeadlineEvent event) {
        handledCount.incrementAndGet();

        switch (channel) {
            case MOBILE_PUSH -> System.out.printf(
                    "[MobilePush -> %s] %s: '%s' due %s (%s)%n",
                    id, event.courseName(), event.assignmentName(), event.dueAt(), event.type());

            case EMAIL -> {
                String subject = "[Deadlines] " + event.type() + " - " + event.assignmentName();
                String body = """
                        Course: %s
                        Assignment: %s
                        Due: %s
                        Published at: %s
                        Type: %s
                        """.formatted(event.courseName(), event.assignmentName(),
                        event.dueAt(), event.publishedAt(), event.type());
                System.out.println("[Email -> " + id + "] " + subject + "\n" + body);
            }

            case DASHBOARD -> System.out.printf(
                    "[Dashboard #%s] %s/%s -> due %s, type=%s%n",
                    id, event.courseName(), event.assignmentName(), event.dueAt(), event.type());
        }
    }

    /** How many events this observer processed. */
    public int handledCount() {
        return handledCount.get();
    }

    @Override
    public String toString() {
        return "NotifierObserver{" + "id='" + id + '\'' + ", channel=" + channel + '}';
    }
}
