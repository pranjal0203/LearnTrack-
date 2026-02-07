# Design and Implementation Notes

## ⚙️ Architecture

The LearnTrack project follows a clear modular design:

com.airtribe.learntrack ├── entity → model classes (Student, Course, Enrollment) ├── service → business logic (manages lists) ├── ui → user interface (Main menu) ├── util → utility tools (IdGenerator, InputValidator) └── exception → custom exceptions

---

## 🧩 Why Use ArrayList Instead of Arrays
- Arrays have a fixed size once created.
- `ArrayList` is dynamic and can grow/shrink as needed.
- It has built-in methods like `.add()`, `.remove()`, and `.contains()` that simplify data management.

All student, course, and enrollment data are stored in **in-memory ArrayLists** for simplicity (no database required).

---

## 🔢 Static Members
`IdGenerator` uses **static counters** so IDs persist as shared global values.

Example:
```java
private static int studentIdCounter;
public static int getNextStudentId() { return studentIdCounter++; }
