import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class TodoApp {
    private JFrame frame;
    private JTextField wishField;
    private DefaultListModel<String> wishListModel;

    public TodoApp() {
        frame = new JFrame("Трекер желаний");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLayout(new BorderLayout());

        wishField = new JTextField();
        JButton addButton = new JButton("Добавить");
        wishListModel = new DefaultListModel<>();
        JList<String> wishList = new JList<>(wishListModel);

        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String wish = wishField.getText();
                if (!wish.isEmpty()) {
                    wishListModel.addElement(wish);
                    wishField.setText("");
                }
            }
        });

        wishList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int index = wishList.getSelectedIndex();
                if (index != -1) {
                    wishListModel.remove(index);
                }
            }
        });

        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new BorderLayout());
        inputPanel.add(wishField, BorderLayout.CENTER);
        inputPanel.add(addButton, BorderLayout.EAST);

        frame.add(inputPanel, BorderLayout.NORTH);
        frame.add(new JScrollPane(wishList), BorderLayout.CENTER);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(TodoApp::new);
    }
} 