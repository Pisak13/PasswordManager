import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class SearchPassword extends JFrame {
    private JPanel titlePanel;
    private JLabel jlTitle;
    private JPanel categoryPanel;
    private JLabel jlCategory;
    private JComboBox<String> categoryComboBox;
    private JPanel resultPanel;
    private JTable resultTable;
   private JScrollPane scrollPane;
   private JPanel buttonPanel;
   private JButton button;
    private Table table;


    public SearchPassword(Table table) {
        this.table = table;

        setTitle("Wyszukaj Hasło po Kategorii");
        setSize(600, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS));


        titlePanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        jlTitle = new JLabel("Wyszukaj Hasło po Kategorii");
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


        resultPanel = new JPanel(new BorderLayout());
         resultTable = new JTable();
         scrollPane = new JScrollPane(resultTable);
        resultPanel.add(scrollPane, BorderLayout.CENTER);
        add(resultPanel);
        resultPanel.setBackground(Color.LIGHT_GRAY);


         buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
         button = new JButton("Wyszukaj");
        buttonPanel.add(button);
        add(buttonPanel);
        buttonPanel.setBackground(Color.LIGHT_GRAY);

        button.addActionListener(e -> {
            String selectedCategory = (String) categoryComboBox.getSelectedItem();
            if (selectedCategory != null) {
                Object[][] searchData = table.searchPasswordByCategory(selectedCategory);
                resultTable.setModel(new DefaultTableModel(searchData, new String[]{"Nazwa", "Hasło", "Kategoria", "Login", "Serwis"}));
            } else {
                JOptionPane.showMessageDialog(this, "Wybierz kategorię do wyszukania.", "Błąd", JOptionPane.ERROR_MESSAGE);
            }
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }
}