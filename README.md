# Observer Pattern – Deadline Board Demo

This Java project shows how the **Observer pattern** works.  
It is a simple example: a teacher changes assignment deadlines, and all students (observers) get updates.

---

## 🧩 Project Idea
The program simulates a system where:
- **Publisher (Subject):** `DeadlineBoard`
- **Observers:** `NotifierObserver` objects that receive notifications (Mobile Push, Email, Dashboard)
- **Event:** `DeadlineEvent` – message about what changed

When a teacher creates, updates, or removes a deadline,  
the board sends this event to all subscribed observers.

---

## 📂 Project Structure

| File | Description |
|------|--------------|
| `DeadlineEvent.java` | Stores information about each event (course, assignment, type, date). |
| `DeadlineObserver.java` | Interface for all observers. |
| `DeadlineBoard.java` | Publisher that keeps observers and sends them updates. |
| `NotifierObserver.java` | Real observer that can show notifications in 3 channels: push, email, dashboard. |
| `App.java` | Main class that runs the example. |

---

## 🧠 How It Works

1. The teacher creates a `DeadlineBoard`.  
2. Observers (students) subscribe to it.  
3. When a new deadline is created or changed,  
   the board **publishes** a new event.  
4. Each observer receives and prints the event message.  
5. One observer can be **unsubscribed** anytime.

---

## 💻 Example Output

[MobilePush -> student_001] Algorithms: 'MST Project' due 2025-11-02 (CREATED)
[Email -> student001@university.edu] [Deadlines] CREATED - MST Project
Course: Algorithms
Assignment: MST Project
Due: 2025-11-02
Published at: 2025-10-26
Type: CREATED

[Dashboard #tile-42] Algorithms/MST Project -> due 2025-11-02, type=CREATED
--- Stats ---
NotifierObserver{id='student_001', channel=MOBILE_PUSH} handled=3
NotifierObserver{id='student001@university.edu', channel=EMAIL} handled=3
NotifierObserver{id='tile-42', channel=DASHBOARD} handled=2

yaml
Копировать код

This output shows that:
- All observers received the first two events.  
- The dashboard stopped receiving updates after `unsubscribe()`.

---

## 🧹 Clean Code Principles

- Clear and simple class and method names  
- Small, single-purpose classes  
- `DeadlineEvent` is immutable (no setters, all `final` fields)  
- Uses `enum` for event type and channel type  
- Easy to read comments and structure

---

## ⚙️ How to Run

### Option 1: Without packages
If all files are in one folder:
```bash
javac *.java
java App
Option 2: With package edu.observer.deadlines
If your files are inside folders:

bash
Копировать код
javac edu/observer/deadlines/*.java
java edu.observer.deadlines.App
✅ Works on Java 17 or newer (tested on Java 23).

🧾 Tests (optional)
If you have ObserverDemoTest.java,
you can run tests with JUnit 5.
It checks that:

The counter grows after new events.

After unsubscribe, the observer stops getting messages.

🗣️ For Defense (Oral Explanation)
“This project uses the Observer pattern.
The DeadlineBoard is the publisher, and the NotifierObserver objects are the subscribers.
When the teacher publishes a new DeadlineEvent, all observers get notified automatically.
The program is clean, clear, and easy to understand.”

📘 License
MIT License — free for educational use.
