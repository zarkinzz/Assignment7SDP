import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Publisher (Subject). Keeps subscribers and notifies them.
 */
public class DeadlineBoard {

    private final List<DeadlineObserver> observers = new ArrayList<>();

    /** Add an observer once. */
    public void subscribe(DeadlineObserver observer) {
        Objects.requireNonNull(observer, "observer");
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    /** Stop sending events to this observer. */
    public void unsubscribe(DeadlineObserver observer) {
        observers.remove(observer);
    }

    /**
     * Notify all observers about the event.
     * We iterate over a copy to avoid modification issues.
     */
    public void publish(DeadlineEvent event) {
        for (DeadlineObserver o : new ArrayList<>(observers)) {
            o.onDeadlineEvent(event);
        }
    }

    /** Read-only list, useful for tests or logging. */
    public List<DeadlineObserver> currentObservers() {
        return Collections.unmodifiableList(observers);
    }
}
