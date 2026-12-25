# Java Swing Practice Exercises

A collection of small desktop GUI exercises built with Java Swing (`javax.swing`) and the Java Date/Time API (`java.time`).

## Projects

### `UserInfoDialog.java`
An interactive form dialog that collects a user's name, area code, and phone number, validates the inputs, and tracks how long it takes to complete the submission.

**Concepts Demonstrated:**
- **Multi-field Swing Dialogs:** Combining multiple `JTextField` components inside a single `JOptionPane.showConfirmDialog`.
- **Input Validation:** Checking for blank inputs and enforcing numeric-only formats using regular expressions (`\\d+`).
- **Execution Timing:** Measuring elapsed time accurately using `LocalDateTime` and `Duration.between()`.

## How to Compile and Run

1. Open a terminal in the project directory.
2. Compile the source file:
   ```bash
   javac UserInfoDialog.java
   ```
3. Run the application:
   ```bash
   java HelloNameDialog
   ```
