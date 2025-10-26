import java.time.LocalDateTime;

/**
 * Small demo: subscribe three observers, publish three events.
 */
public class App {
    public static void main(String[] args) {
        DeadlineBoard board = new DeadlineBoard();

        NotifierObserver push = new NotifierObserver("student_001", NotifierObserver.Channel.MOBILE_PUSH);
        NotifierObserver email = new NotifierObserver("student001@university.edu", NotifierObserver.Channel.EMAIL);
        NotifierObserver widget = new NotifierObserver("tile-42", NotifierObserver.Channel.DASHBOARD);

        board.subscribe(push);
        board.subscribe(email);
        board.subscribe(widget);

        // created
        board.publish(new DeadlineEvent(
                "Algorithms", "MST Project",
                LocalDateTime.now().plusDays(7),
                DeadlineEvent.Type.CREATED, LocalDateTime.now()
        ));

        // updated (deadline moved)
        board.publish(new DeadlineEvent(
                "Algorithms", "MST Project",
                LocalDateTime.now().plusDays(9),
                DeadlineEvent.Type.UPDATED, LocalDateTime.now()
        ));

        // unsubscribe one observer to show dynamics
        board.unsubscribe(widget);

        // removed
        board.publish(new DeadlineEvent(
                "Algorithms", "MST Project",
                LocalDateTime.now().plusDays(9),
                DeadlineEvent.Type.REMOVED, LocalDateTime.now()
        ));

        // quick stats
        System.out.println("--- Stats ---");
        System.out.println(push + " handled=" + push.handledCount());
        System.out.println(email + " handled=" + email.handledCount());
        System.out.println(widget + " handled=" + widget.handledCount());
    }
}
