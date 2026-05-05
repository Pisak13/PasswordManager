import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class Password extends JFrame {
    private JPanel titlePanel;
    private JLabel jlTitle;
    private JPanel nazwaPanel;
    private JLabel jlNazwa;
    private JTextField tfNazwa;
    private JPanel boxPanel;
    private JLabel jlgenpass;
    private JCheckBox pass;
    private JPanel hasloPanel;
    private JLabel jlHaslo;
    private JTextField tfHaslo;
    private JPanel kategoriaPanel;
    private JLabel jlKategoria;
    private Table table;
    private JComboBox<String >categoryComboBox;
    private JPanel loginPanel;
   private JLabel jlLogin;
   private JTextField tfLogin;
   private  JPanel wwwPanel;
    private JLabel jlWWW;
    private JTextField tfWWW;
    private JPanel buttonPanel;
   private JButton button;

    public Password(Table table) {
        this.table = table;

        setTitle("Dodaj Hasło");
        setSize(600, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS));


        titlePanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        jlTitle = new JLabel("Dodaj hasło");
        titlePanel.add(jlTitle);
        add(titlePanel);
        titlePanel.setBackground(Color.LIGHT_GRAY);


        nazwaPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        jlNazwa = new JLabel("Nazwa: ");
        tfNazwa = new JTextField(15);
        nazwaPanel.add(jlNazwa);
        nazwaPanel.add(tfNazwa);
        add(nazwaPanel);
        nazwaPanel.setBackground(Color.LIGHT_GRAY);

        boxPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        jlgenpass = new JLabel("Wygeneruj Hasło");
        pass = new JCheckBox();
        pass.setBackground(Color.LIGHT_GRAY);
        boxPanel.add(jlgenpass);
        boxPanel.add(pass);
        boxPanel.setBackground(Color.LIGHT_GRAY);
        add(boxPanel);


        hasloPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        jlHaslo = new JLabel("Hasło: ");
        tfHaslo = new JTextField(15);
        hasloPanel.add(jlHaslo);
        hasloPanel.add(tfHaslo);
        add(hasloPanel);
        hasloPanel.setBackground(Color.LIGHT_GRAY);


        kategoriaPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        jlKategoria = new JLabel("Kategoria: ");
         categoryComboBox = new JComboBox<>();
        for (String category : table.getCategories()) {
            categoryComboBox.addItem(category);
        }
        kategoriaPanel.add(jlKategoria);
        kategoriaPanel.add(categoryComboBox);
        add(kategoriaPanel);
        kategoriaPanel.setBackground(Color.LIGHT_GRAY);


         loginPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
         jlLogin = new JLabel("Login: ");
         tfLogin = new JTextField(15);
        loginPanel.add(jlLogin);
        loginPanel.add(tfLogin);
        add(loginPanel);
        loginPanel.setBackground(Color.LIGHT_GRAY);


         wwwPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
         jlWWW = new JLabel("Serwis: ");
         tfWWW = new JTextField(15);
        wwwPanel.add(jlWWW);
        wwwPanel.add(tfWWW);
        add(wwwPanel);
        wwwPanel.setBackground(Color.LIGHT_GRAY);


         buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
         button = new JButton("Dodaj");
        buttonPanel.add(button);
        add(buttonPanel);
        buttonPanel.setBackground(Color.LIGHT_GRAY);

        button.addActionListener(e -> {
            String nazwa = tfNazwa.getText().trim();
            String haslo = tfHaslo.getText().trim();
            String kategoria = (String) categoryComboBox.getSelectedItem();
            String login = tfLogin.getText().trim();
            String serwis = tfWWW.getText().trim();

            if (nazwa.isEmpty() || haslo.isEmpty() || kategoria == null) {
                JOptionPane.showMessageDialog(this, "Proszę wprowadzić nazwę, hasło i wybrać kategorię.", "Błąd", JOptionPane.ERROR_MESSAGE);
            } else {
                table.addPassword(nazwa, haslo, kategoria, login, serwis);
                this.dispose();
            }
        });

        pass.addActionListener(e -> {
            tfHaslo.setText(generatePassword(12));
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }

    static String generatePassword(int length) {
        final String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        Random random = new Random();
        StringBuilder password = new StringBuilder();
        for (int i = 0; i < length; i++) {
            password.append(chars.charAt(random.nextInt(chars.length())));
        }
        return password.toString();
    }

}

class RemovePassword extends JFrame {
private  JPanel titlePanel;
private JLabel jlTitle;
private JPanel listPanel;
   private JTable passwordTable;
   private JScrollPane scrollPane;
   private JPanel buttonPanel;
   private JButton button;
   private Table table;

    public RemovePassword(Table table) {
        this.table = table;

        setTitle("Usuń Hasło");
        setSize(600, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS));


         titlePanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
         jlTitle = new JLabel("Usuń hasło");
        titlePanel.add(jlTitle);
        this.add(titlePanel);
        titlePanel.setBackground(Color.LIGHT_GRAY);


         listPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
         passwordTable = new JTable(table.getData(), new String[]{"Nazwa", "Hasło", "Kategoria", "Login", "Serwis"});
        passwordTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
         scrollPane = new JScrollPane(passwordTable);
        listPanel.add(scrollPane);
        add(listPanel);
        listPanel.setBackground(Color.LIGHT_GRAY);


         buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
         button = new JButton("Usuń");
        buttonPanel.add(button);
        add(buttonPanel);
        buttonPanel.setBackground(Color.LIGHT_GRAY);

        button.addActionListener(e -> {
            int selectedRow = passwordTable.getSelectedRow();
            if (selectedRow != -1) {
                table.removePassword(selectedRow);
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Wybierz wiersz do usunięcia.", "Błąd", JOptionPane.ERROR_MESSAGE);
            }
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }
}
class EditPassword extends JFrame {


    private Table table;
    private int rowIndex;
    private JPanel titlePanel;
    private JLabel jlTitle;
    private JPanel nazwaPanel;
    private JLabel jlNazwa;
    private JTextField tfNazwa;
    private JPanel boxPanel;
    private JLabel jlgenpass;
    private JCheckBox pass;
    private JPanel hasloPanel;
    private JLabel jlHaslo;
    private JTextField tfHaslo;
    private JPanel kategoriaPanel;
    private JLabel jlKategoria;
    private JComboBox<String >categoryComboBox;
    private JPanel loginPanel;
    private JLabel jlLogin;
    private JTextField tfLogin;
    private  JPanel wwwPanel;
    private JLabel jlWWW;
    private JTextField tfWWW;
    private JPanel buttonPanel;
    private JButton button;

    public EditPassword(Table table, int rowIndex, Object[] rowData) {
        this.table = table;
        this.rowIndex = rowIndex;

        setTitle("Edytuj Hasło");
        setSize(600, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS));


         titlePanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
         jlTitle = new JLabel("Edytuj hasło");
        titlePanel.add(jlTitle);
        add(titlePanel);
        titlePanel.setBackground(Color.LIGHT_GRAY);


         nazwaPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
         jlNazwa = new JLabel("Nazwa: ");
         tfNazwa = new JTextField(15);
        tfNazwa.setText(rowData[0].toString());
        nazwaPanel.add(jlNazwa);
        nazwaPanel.add(tfNazwa);
        add(nazwaPanel);
        nazwaPanel.setBackground(Color.LIGHT_GRAY);


         boxPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
         jlgenpass = new JLabel("Wygeneruj Hasło");
        pass = new JCheckBox();
        pass.setBackground(Color.LIGHT_GRAY);
        boxPanel.add(jlgenpass);
        boxPanel.add(pass);
        boxPanel.setBackground(Color.LIGHT_GRAY);
        add(boxPanel);


         hasloPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
         jlHaslo = new JLabel("Hasło: ");
         tfHaslo = new JTextField(15);
        tfHaslo.setText(rowData[1].toString());
        hasloPanel.add(jlHaslo);
        hasloPanel.add(tfHaslo);
        add(hasloPanel);
        hasloPanel.setBackground(Color.LIGHT_GRAY);


         kategoriaPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
         jlKategoria = new JLabel("Kategoria: ");
         categoryComboBox = new JComboBox<>();
        for (String category : table.getCategories()) {
            categoryComboBox.addItem(category);
        }
        categoryComboBox.setSelectedItem(rowData[2].toString());
        kategoriaPanel.add(jlKategoria);
        kategoriaPanel.add(categoryComboBox);
        add(kategoriaPanel);
        kategoriaPanel.setBackground(Color.LIGHT_GRAY);


         loginPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
         jlLogin = new JLabel("Login: ");
         tfLogin = new JTextField(15);
        tfLogin.setText(rowData[3] != null ? rowData[3].toString() : "");
        loginPanel.add(jlLogin);
        loginPanel.add(tfLogin);
        add(loginPanel);
        loginPanel.setBackground(Color.LIGHT_GRAY);


         wwwPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
         jlWWW = new JLabel("Serwis: ");
         tfWWW = new JTextField(15);
        tfWWW.setText(rowData[4] != null ? rowData[4].toString() : "");
        wwwPanel.add(jlWWW);
        wwwPanel.add(tfWWW);
        add(wwwPanel);
        wwwPanel.setBackground(Color.LIGHT_GRAY);


         buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
         button = new JButton("Zaktualizuj");
        buttonPanel.add(button);
        add(buttonPanel);
        buttonPanel.setBackground(Color.LIGHT_GRAY);

        button.addActionListener(e -> {
            String nazwa = tfNazwa.getText().trim();
            String haslo = tfHaslo.getText().trim();
            String kategoria = (String) categoryComboBox.getSelectedItem();
            String login = tfLogin.getText().trim();
            String serwis = tfWWW.getText().trim();

            if (nazwa.isEmpty() || haslo.isEmpty() || kategoria == null) {
                JOptionPane.showMessageDialog(this, "Proszę wprowadzić nazwę, hasło i wybrać kategorię.", "Błąd", JOptionPane.ERROR_MESSAGE);
            } else {
                table.updatePassword(rowIndex, nazwa, haslo, kategoria, login, serwis);
                this.dispose();
            }
        });

        pass.addActionListener(e -> {
            tfHaslo.setText(Password.generatePassword(12));
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }
}
