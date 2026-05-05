import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Comparator;


public class Table {
    private JPanel panel;
    private JTable tabela;
    private JScrollPane jsp;

    private String[] columes = {"Nazwa", "Hasło", "Kategoria", "Login", "Serwis"};
    static Object[][] data;
    private DefaultTableModel model;
    private ArrayList<String> categories;
    private MenuBar menubar;
    private JLabel easterEggLabel;

    public Table(MenuBar menubar) {

        this.menubar = menubar;
        panel = new JPanel();
        data = new Object[][]{};
        categories = new ArrayList<>();

        model = new DefaultTableModel(data, columes);
        tabela = new JTable(model);
        tabela.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int selectedRow = tabela.getSelectedRow();
                    if (selectedRow != -1) {
                        editPassword(selectedRow);
                    }
                }
            }
        });
        jsp = new JScrollPane(tabela);

        panel.setLayout(new BorderLayout());
        panel.add(jsp, BorderLayout.CENTER);

        easterEggLabel = new JLabel();
        easterEggLabel.setHorizontalAlignment(JLabel.CENTER);
        panel.add(easterEggLabel, BorderLayout.SOUTH);
    }

    public JPanel getPanel() {
        return panel;
    }

    public void loadPasswords(String filePath, String masterPassword) {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            model.setRowCount(0);
            categories.clear();
            boolean firstLine = true;
            boolean secondLine = true;
            while ((line = br.readLine()) != null) {
                if (firstLine) {
                    firstLine = false;
                    String storedHash = line;
                    String providedHash = hashPassword(masterPassword);
                    if (!storedHash.equals(providedHash)) {
                        JOptionPane.showMessageDialog(panel, "Nieprawidłowe hasło.", "Błąd", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                } else if (secondLine) {
                    secondLine = false;
                    menubar.updateTimestamp();
                } else {
                    String[] values = decrypt(line, masterPassword).split("[,;]");
                    if (values.length == columes.length) {
                        model.addRow(values);
                        if (!categories.contains(values[2])) {
                            categories.add(values[2]);
                        }
                    } else {

                        Object[] row = new Object[columes.length];
                        for (int i = 0; i < values.length; i++) {
                            row[i] = values[i];
                        }
                        model.addRow(row);
                        if (!categories.contains(row[2].toString())) {
                            categories.add(row[2] == null ? "" : row[2].toString());
                        }
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(panel, "Błąd podczas odczytu pliku: " + e.getMessage(), "Błąd", JOptionPane.ERROR_MESSAGE);
        }
    }
    private String decrypt(String text, String password) {
        int shift = password.length();
        StringBuilder result = new StringBuilder();
        for (char ch : text.toCharArray()) {
            if (Character.isLetter(ch)) {
                if (Character.isUpperCase(ch)) {
                    result.append((char) ('A' + (ch - 'A' - shift + 26) % 26));
                } else {
                    result.append((char) ('a' + (ch - 'a' - shift + 26) % 26));
                }
            } else if (Character.isDigit(ch)) {
                result.append((char) ('0' + (ch - '0' - shift + 10) % 10));
            } else {
                result.append(ch);
            }
        }
        return result.toString();
    }
    static String encrypt(String text, String password) {
        int shift = password.length();
        StringBuilder result = new StringBuilder();
        for (char ch : text.toCharArray()) {
            if (Character.isLetter(ch)) {
                if (Character.isUpperCase(ch)) {
                    result.append((char) ('A' + (ch - 'A' + shift) % 26));
                } else {
                    result.append((char) ('a' + (ch - 'a' + shift) % 26));
                }
            } else if (Character.isDigit(ch)) {
                result.append((char) ('0' + (ch - '0' + shift) % 10));
            } else {
                result.append(ch);
            }
        }
        return result.toString();
    }

    static String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(password.getBytes());
            return Base64.getEncoder().encodeToString(hash);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Error while hashing password", e);
        }
    }

    public void addPassword(String nazwa, String haslo, String kategoria, String login, String serwis) {
        model.addRow(new Object[]{nazwa, haslo, kategoria, login, serwis});
        if (!categories.contains(kategoria)) {
            categories.add(kategoria);
        }
        if (nazwa.equals("PJATK")||nazwa.equals("pjatk")) {
            showEasterEgg();
        }
    }


    public void addCategory(String category) {
        if (!categories.contains(category)) {
            categories.add(category);
        }
    }

    public ArrayList<String> getCategories() {
        return categories;
    }

    public Object[][] getData() {
        int rowCount = model.getRowCount();
        int columnCount = model.getColumnCount();
        Object[][] data = new Object[rowCount][columnCount];
        for (int i = 0; i < rowCount; i++) {
            for (int j = 0; j < columnCount; j++) {
                data[i][j] = model.getValueAt(i, j);
            }
        }
        return data;
    }

    public void removePassword(int rowIndex) {
        if (rowIndex >= 0 && rowIndex < model.getRowCount()) {
            model.removeRow(rowIndex);
        } else {
            JOptionPane.showMessageDialog(panel, "Wybierz poprawny wiersz do usunięcia.", "Błąd", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void removeCategory(String category) {
        if (categories.contains(category)) {
            categories.remove(category);
            for (int i = model.getRowCount() - 1; i >= 0; i--) {
                if (model.getValueAt(i, 2).equals(category)) {
                    model.removeRow(i);
                }
            }
        } else {
            JOptionPane.showMessageDialog(panel, "Kategoria nie istnieje.", "Błąd", JOptionPane.ERROR_MESSAGE);
        }
    }

    public Object[][] searchPasswordByCategory(String category) {
        ArrayList<Object[]> result = new ArrayList<>();
        for (int i = 0; i < model.getRowCount(); i++) {
            if (model.getValueAt(i, 2).equals(category)) {
                Object[] row = new Object[model.getColumnCount()];
                for (int j = 0; j < model.getColumnCount(); j++) {
                    row[j] = model.getValueAt(i, j);
                }
                result.add(row);
            }
        }
        return result.toArray(new Object[0][]);
    }

    public void editPassword(int rowIndex) {
        Object[] rowData = new Object[model.getColumnCount()];
        for (int i = 0; i < model.getColumnCount(); i++) {
            rowData[i] = model.getValueAt(rowIndex, i);
        }
        new EditPassword(this, rowIndex, rowData);
    }

    public void updatePassword(int rowIndex, String nazwa, String haslo, String kategoria, String login, String serwis) {
        model.setValueAt(nazwa, rowIndex, 0);
        model.setValueAt(haslo, rowIndex, 1);
        model.setValueAt(kategoria, rowIndex, 2);
        model.setValueAt(login, rowIndex, 3);
        model.setValueAt(serwis, rowIndex, 4);
    }

    public void sortPasswords(int primaryColumn, int secondaryColumn) {
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(model);
        sorter.setComparator(primaryColumn, Comparator.comparing(String::valueOf));
        sorter.setComparator(secondaryColumn, Comparator.comparing(String::valueOf));
        ArrayList<RowSorter.SortKey> sortKeys = new ArrayList<>();
        sortKeys.add(new RowSorter.SortKey(primaryColumn, SortOrder.ASCENDING));
        sortKeys.add(new RowSorter.SortKey(secondaryColumn, SortOrder.ASCENDING));
        sorter.setSortKeys(sortKeys);
        tabela.setRowSorter(sorter);
    }
    private void showEasterEgg() {
        try {
            ImageIcon imageIcon = new ImageIcon("Photo/pjatk.png");
            easterEggLabel.setIcon(imageIcon);
            easterEggLabel.setText(null);
        } catch (Exception e) {
            e.printStackTrace();

        }
    }
    }

