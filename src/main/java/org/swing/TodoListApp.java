package org.swing;

import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class TodoListApp {
    private JPanel mainPanel;
    private JTextField taskInput;
    private JButton addButton;
    private JList<String> taskList;
    private JButton deleteButton;
    private JLabel counterLabel;
    private final DefaultListModel<String> listModel;

    public TodoListApp() {
        listModel = new DefaultListModel<>();
        taskList.setModel(listModel);

        addButton.addActionListener(_ -> addTask());
        taskInput.addActionListener(_ -> addTask());

        deleteButton.addActionListener(_ -> deleteSelected());

        taskList.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int idx = taskList.locationToIndex(e.getPoint());
                    if (idx >= 0 && taskList.getCellBounds(idx, idx).contains(e.getPoint())) {
                        listModel.remove(idx);
                        updateCounter();
                    }
                }
            }
        });

        updateCounter();
    }

    private void addTask() {
        String text = taskInput.getText().trim();
        if (text.isEmpty()) {
            JOptionPane.showMessageDialog(
                    mainPanel,
                    "Treść zadania nie może być pusta!",
                    "Błąd walidacji",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }
        listModel.addElement(text);
        taskInput.setText("");
        taskInput.requestFocusInWindow();
        updateCounter();
    }

    private void deleteSelected() {
        int selected = taskList.getSelectedIndex();
        if (selected < 0) {
            JOptionPane.showMessageDialog(
                    mainPanel,
                    "Najpierw zaznacz zadanie do usunięcia.",
                    "Brak zaznaczenia",
                    JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }
        listModel.remove(selected);
        updateCounter();
    }

    private void updateCounter() {
        counterLabel.setText("Liczba zadań: " + listModel.getSize());
    }

    public JPanel getMainPanel() {
        return mainPanel;
    }

    static void main() {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Menedżer zadań (To-Do List)");
            frame.setContentPane(new TodoListApp().mainPanel);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(520, 420);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
