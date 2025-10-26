/**
 * Observer: classes implement this to receive events from the board.
 */
public interface DeadlineObserver {
    void onDeadlineEvent(DeadlineEvent event);
}
