# To-Do List Application (Java Swing & AWT)

**Name:** Samiksha Sachin Patil  
**Roll No.:** IT2369 | **Div:** C  
**Course / Activity:** OOP CIE-2 Activity-6  

---

## Overview
A desktop **To-Do List Application** built using Java GUI programming concepts including **Swing**, **AWT**, **Layout Managers**, and **Event Handling**. Users can add tasks, tick checkboxes to mark tasks as completed (with strikethrough styling), delete checked tasks, or clear the entire list.

## Features
* **Add Tasks:** Type a task and click **Add Task** or press **Enter**.
* **Checkbox Completion:** Tick any task's checkbox to strike through and gray out the text; untick to restore.
* **Delete Checked:** Removes all currently ticked tasks in one click.
* **Clear All:** Empties the entire task list.
* **Input Validation:** Displays warning dialogs (`JOptionPane`) for empty inputs or when deleting without selecting any task.

## GUI Concepts Used
| Concept | Classes / Interfaces | Usage |
| :--- | :--- | :--- |
| **Swing Components** | `JFrame`, `JPanel`, `JTextField`, `JCheckBox`, `JButton`, `JLabel`, `JScrollPane`, `JOptionPane` | Core window, input bar, interactive task list, and dialog boxes. |
| **AWT Classes** | `Color`, `Font`, `Dimension` | Customizing typography, component sizes, and theme colors. |
| **Layout Managers** | `BorderLayout`, `GridLayout`, `BoxLayout`, `FlowLayout` | Structuring the main frame, header banner, vertical task list, and button bar. |
| **Event Handling** | `ActionListener`, `ItemListener` | Handling button clicks, `Enter` key submission, and checkbox state changes. |

## Prerequisites
* **Java Development Kit (JDK) 8** or higher installed and configured in your system `PATH`.

## How to Compile and Run
1. Save the source code as `ToDoListApp.java`.
2. Open **Command Prompt (`cmd`)** or terminal in the folder containing the file.
3. Compile the program:
   ```cmd
   javac ToDoListApp.java
