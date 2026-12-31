# Java Swing – Welcome Application

## Project Description
This is a simple Java GUI application developed using Java Swing. It contains a text field and a button to check the entered name.

## Technologies Used
- Java
- Java Swing
- AWT Event Handling

## Features
1. Displays a window titled **Welcome**.
2. Allows the user to enter a name.
3. If the entered name is `guhan`, it displays a welcome message.
4. If the entered name is different, it displays an error message.
5. Opens a second window when the correct name is entered.
6. The second window contains another button.

## Components Used
- `JFrame` – Creates GUI windows.
- `JTextField` – Accepts user input.
- `JButton` – Creates clickable buttons.
- `JOptionPane` – Displays message dialogs.
- `ActionListener` – Handles button-click events.
- `ActionEvent` – Identifies the button event.

## How to Run

1. Save the source code as `MyFrame.java`.
2. Open the terminal in the project folder.
3. Compile the program:

```bash
javac MyFrame.java
```

4. Run the program by creating an object of the class:

```bash
java Main
```

**Note:** Add a `main()` method inside `MyFrame` before running:

```java
public static void main(String[] args) {
    new MyFrame();
}
```

## Expected Output
- A window appears with a text field and a button.
- Entering `guhan` displays a welcome message and opens the second window.
- Entering another name displays an error message.

## Project Type
Beginner-level Java GUI Application.
