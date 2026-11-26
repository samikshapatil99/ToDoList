/*
 * Name : Samiksha Sachin Patil
 * Roll no. : IT2369 DIV : C
 * OOP CIE-2 Activity-6
 */

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ToDoListApp extends JFrame implements ActionListener {

    private JPanel taskPanel;
    private List<JCheckBox> checkBoxes = new ArrayList<>();
    private JTextField taskField;
    private JButton addBtn, deleteCheckedBtn, clearBtn;

    public ToDoListApp() {
        setTitle("To-Do List Application - OOP CIE-2 Activity-6");
        setSize(750, 620);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(12, 12));

        Font headerFont = new Font("SansSerif", Font.BOLD, 18);
        Font uiFont = new Font("SansSerif", Font.PLAIN, 18);
        Font boldUiFont = new Font("SansSerif", Font.BOLD, 17);

        // 1. NORTH: Student Details Banner + Task Input Bar
        JPanel northContainer = new JPanel(new BorderLayout());

        JPanel headerPanel = new JPanel(new GridLayout(3, 1, 4, 4));
        headerPanel.setBackground(new Color(33, 47, 61));
        headerPanel.setBorder(new EmptyBorder(14, 20, 14, 20));

        JLabel l1 = new JLabel("Name : Samiksha Sachin Patil");
        JLabel l2 = new JLabel("Roll no. : IT2369 DIV : C");
        JLabel l3 = new JLabel("OOP CIE-2 Activity-6");

        for (JLabel lbl : new JLabel[]{l1, l2, l3}) {
            lbl.setFont(headerFont);
            lbl.setForeground(Color.WHITE);
            headerPanel.add(lbl);
        }

        JPanel inputPanel = new JPanel(new BorderLayout(12, 0));
        inputPanel.setBorder(new EmptyBorder(15, 20, 10, 20));

        JLabel newTaskLbl = new JLabel("New Task: ");
        newTaskLbl.setFont(boldUiFont);

        taskField = new JTextField();
        taskField.setFont(uiFont);
        taskField.setPreferredSize(new Dimension(300, 42));
        taskField.addActionListener(this); // Press Enter to add

        addBtn = new JButton("Add Task");
        addBtn.setFont(boldUiFont);
        addBtn.setPreferredSize(new Dimension(130, 42));
        addBtn.addActionListener(this);

        inputPanel.add(newTaskLbl, BorderLayout.WEST);
        inputPanel.add(taskField, BorderLayout.CENTER);
        inputPanel.add(addBtn, BorderLayout.EAST);

        northContainer.add(headerPanel, BorderLayout.NORTH);
        northContainer.add(inputPanel, BorderLayout.SOUTH);
        add(northContainer, BorderLayout.NORTH);

        // 2. CENTER: Scrollable Panel of Checkboxes (BoxLayout)
        taskPanel = new JPanel();
        taskPanel.setLayout(new BoxLayout(taskPanel, BoxLayout.Y_AXIS));
        taskPanel.setBackground(Color.WHITE);
        taskPanel.setBorder(new EmptyBorder(12, 16, 12, 16));

        TitledBorder titledBorder = BorderFactory.createTitledBorder("Your Tasks (Tick when done)");
        titledBorder.setTitleFont(boldUiFont);

        JScrollPane scrollPane = new JScrollPane(taskPanel);
        scrollPane.setBorder(BorderFactory.createCompoundBorder(
                new EmptyBorder(0, 20, 0, 20),
                titledBorder
        ));
        add(scrollPane, BorderLayout.CENTER);

        // 3. SOUTH: Action Buttons (FlowLayout)
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 16, 14));
        deleteCheckedBtn = new JButton("Delete Checked");
        clearBtn = new JButton("Clear All");

        deleteCheckedBtn.setFont(boldUiFont);
        clearBtn.setFont(boldUiFont);
        deleteCheckedBtn.setPreferredSize(new Dimension(180, 44));
        clearBtn.setPreferredSize(new Dimension(140, 44));

        deleteCheckedBtn.addActionListener(this);
        clearBtn.addActionListener(this);

        buttonPanel.add(deleteCheckedBtn);
        buttonPanel.add(clearBtn);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void addTask(String text) {
        JCheckBox cb = new JCheckBox(text);
        cb.setFont(new Font("SansSerif", Font.PLAIN, 20));
        cb.setBackground(Color.WHITE);
        cb.setBorder(new EmptyBorder(8, 8, 8, 8));
        cb.setIconTextGap(12);

        // Toggle strikethrough and gray text when checkbox is ticked/unticked
        cb.addItemListener(e -> {
            if (cb.isSelected()) {
                cb.setText("<html><strike>" + text + "</strike></html>");
                cb.setForeground(Color.GRAY);
            } else {
                cb.setText(text);
                cb.setForeground(Color.BLACK);
            }
        });

        checkBoxes.add(cb);
        taskPanel.add(cb);
        taskPanel.revalidate();
        taskPanel.repaint();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();

        if (src == addBtn || src == taskField) {
            String task = taskField.getText().trim();
            if (task.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a task.", "Empty Input", JOptionPane.WARNING_MESSAGE);
                return;
            }
            addTask(task);
            taskField.setText("");
        } else if (src == deleteCheckedBtn) {
            Iterator<JCheckBox> it = checkBoxes.iterator();
            boolean removed = false;
            while (it.hasNext()) {
                JCheckBox cb = it.next();
                if (cb.isSelected()) {
                    taskPanel.remove(cb);
                    it.remove();
                    removed = true;
                }
            }
            if (!removed) {
                JOptionPane.showMessageDialog(this, "Tick at least one task to delete.", "No Selection", JOptionPane.INFORMATION_MESSAGE);
            }
            taskPanel.revalidate();
            taskPanel.repaint();
        } else if (src == clearBtn) {
            checkBoxes.clear();
            taskPanel.removeAll();
            taskPanel.revalidate();
            taskPanel.repaint();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ToDoListApp().setVisible(true));
    }
}