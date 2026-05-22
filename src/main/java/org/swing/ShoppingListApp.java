package org.swing;

import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class ShoppingListApp {
    private JPanel mainPanel;
    private JTextField itemInput;
    private JButton addButton;
    private JList<String> itemsList;
    private JButton deleteButton;
    private final DefaultListModel<String> listModel;

    public ShoppingListApp() {
        listModel = new DefaultListModel<>();
        itemsList.setModel(listModel);

        addButton.addActionListener(_ -> addItem());
        itemInput.addActionListener(_ -> addItem());

        deleteButton.addActionListener(_ -> {
            int selected = itemsList.getSelectedIndex();
            if (selected >= 0) {
                listModel.remove(selected);
            }
        });
    }

    private void addItem() {
        String text = itemInput.getText().trim();
        if (!text.isEmpty()) {
            listModel.addElement(text);
            itemInput.setText("");
        }
    }

    public JPanel getMainPanel() {
        return mainPanel;
    }

    static void main() {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Lista zakupów");
            frame.setContentPane(new ShoppingListApp().mainPanel);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(500, 400);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
