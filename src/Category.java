import javax.swing.*;
import java.awt.*;


public class Category extends JFrame {
    private JPanel CategoryPanel;
    private JLabel label;
    private JTextField textField;
    private JButton okButton;
    private Table table;

    public Category(Table table) {
        this.table = table;

        this.setTitle("Dodaj kategorię");
        this.setSize(300, 150);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);


        CategoryPanel = new JPanel(new FlowLayout());
        label = new JLabel("Kategoria:");
        textField = new JTextField(20);
        okButton = new JButton("OK");

        CategoryPanel.setBackground(Color.LIGHT_GRAY);

        CategoryPanel.add(Box.createVerticalStrut(20));
        CategoryPanel.add(label);
        CategoryPanel.add(Box.createVerticalStrut(15));
        CategoryPanel.add(textField);
        CategoryPanel.add(Box.createVerticalStrut(15));
        CategoryPanel.add(okButton);

        this.add(CategoryPanel);

        okButton.addActionListener(e -> {
            String category = textField.getText();
            if (category != null && !category.isEmpty()) {
                table.addCategory(category);
            }
            dispose();
        });

        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }
}

class RemoveCategory extends JFrame {
    private JPanel titlePanel;
    private JLabel jlTitle;
    private JPanel categoryPanel;
    private JLabel jlCategory;
    private JComboBox<String> categoryComboBox;
    private JPanel buttonPanel;
     private JButton button;
    private Table table;

    public RemoveCategory(Table table) {
        this.table = table;

        setTitle("Usuń Kategorię");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS));


        titlePanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        jlTitle = new JLabel("Usuń Kategorię");
        titlePanel.add(jlTitle);
        add(titlePanel);
        titlePanel.setBackground(Color.LIGHT_GRAY);


        categoryPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        jlCategory = new JLabel("Wybierz Kategorię: ");
        categoryComboBox = new JComboBox<>();
        for (String category : table.getCategories()) {
            categoryComboBox.addItem(category);
        }
        categoryPanel.add(jlCategory);
        categoryPanel.add(categoryComboBox);
        add(categoryPanel);
        categoryPanel.setBackground(Color.LIGHT_GRAY);


         buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
         button = new JButton("Usuń");
        buttonPanel.add(button);
        add(buttonPanel);
        buttonPanel.setBackground(Color.LIGHT_GRAY);

        button.addActionListener(e -> {
            String selectedCategory = (String) categoryComboBox.getSelectedItem();
            if (selectedCategory != null) {
                table.removeCategory(selectedCategory);
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Wybierz kategorię do usunięcia.", "Błąd", JOptionPane.ERROR_MESSAGE);
            }
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }
}



