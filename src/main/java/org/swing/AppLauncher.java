package org.swing;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

public class AppLauncher {
    static void main() {
        SwingUtilities.invokeLater(() -> {
            String[] options = {"Lista zakupów", "Menedżer zadań"};
            int choice = JOptionPane.showOptionDialog(
                    null,
                    "Którą aplikację uruchomić?",
                    "Swing UI Designer — Listy i Modele",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    options,
                    options[0]
            );

            JFrame frame = switch (choice) {
                case 0 -> buildFrame("Lista zakupów", new ShoppingListApp().getMainPanel());
                case 1 -> buildFrame("Menedżer zadań (To-Do List)", new TodoListApp().getMainPanel());
                default -> null;
            };

            if (frame == null) {
                System.exit(0);
                return;
            }
            frame.setVisible(true);
        });
    }

    private static JFrame buildFrame(String title, java.awt.Container content) {
        JFrame frame = new JFrame(title);
        frame.setContentPane(content);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(520, 420);
        frame.setLocationRelativeTo(null);
        return frame;
    }
}
