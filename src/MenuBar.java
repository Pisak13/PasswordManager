import javax.swing.*;
import java.awt.*;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.StringJoiner;

public class MenuBar {
    JMenuBar mb;
    JMenu P;
    JMenu K;
    JMenu S;
    JMenu H;
    JMenu W;
    JMenuItem m2, m3, m4, m6, m7, m8, m9;
    JMenuItem sortByNameAndCategory, sortByCategoryAndName;
    Table table;
    private String filePath;
    private String masterPassword;
    private JLabel timestampLabel;

    public MenuBar() {
        mb = new JMenuBar();
        P = new JMenu("Plik");
        K = new JMenu("Kategorie");
        S = new JMenu("Sortuj");
        H = new JMenu("Hasło");
        W = new JMenu("Wyszukaj");


        m2 = new JMenuItem("Zapisz");
        m3 = new JMenuItem("Dodaj kategorię");
        m4 = new JMenuItem("Usuń kategorię");
        m6 = new JMenuItem("Dodaj hasło");
        m7 = new JMenuItem("Usuń hasło");
        m8 = new JMenuItem("Wyszukaj hasła po kategorii");
        m9 = new JMenuItem("Otwórz plik");
        sortByNameAndCategory = new JMenuItem("Sortuj wg Nazwa i Kategoria");
        sortByCategoryAndName = new JMenuItem("Sortuj wg Kategoria i Nazwa");

        timestampLabel = new JLabel();
        updateTimestamp();

        P.add(m2);
        P.add(m9);

        K.add(m3);
        K.add(m4);

        S.add(sortByNameAndCategory);
        S.add(sortByCategoryAndName);

        H.add(m6);
        H.add(m7);
        W.add(m8);

        mb.add(P);
        mb.add(K);
        mb.add(S);
        mb.add(H);
        mb.add(W);

        mb.add(Box.createHorizontalGlue());
        mb.add(timestampLabel);
        mb.setBackground(Color.LIGHT_GRAY);

        m2.addActionListener(e -> {
            saveEncryptedFile(filePath, table.getData(), masterPassword);
        });

        m9.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setCurrentDirectory(new File("."));
            fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);

            int result = fileChooser.showOpenDialog(null);
            if (result == JFileChooser.APPROVE_OPTION) {
                String filePath = fileChooser.getSelectedFile().getAbsolutePath();
                String password = JOptionPane.showInputDialog(null, "Podaj hasło:");
                if (password != null) {
                    table.loadPasswords(filePath, password);
                }
            }
        });

        m3.addActionListener(e -> SwingUtilities.invokeLater(() -> new Category(table)));
        m4.addActionListener(e -> SwingUtilities.invokeLater(() -> new RemoveCategory(table)));

        m6.addActionListener(e -> SwingUtilities.invokeLater(() -> new Password(table)));
        m7.addActionListener(e -> SwingUtilities.invokeLater(() -> new RemovePassword(table)));
        m8.addActionListener(e -> SwingUtilities.invokeLater(() -> new SearchPassword(table)));


        sortByNameAndCategory.addActionListener(e -> table.sortPasswords(0, 2));
        sortByCategoryAndName.addActionListener(e -> table.sortPasswords(2, 0));
    }

    private void saveEncryptedFile(String filePath, Object[][] data, String masterPassword) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            String masterPasswordHash = table.hashPassword(masterPassword);
            writer.write(masterPasswordHash);
            writer.newLine();
            writer.write(getCurrentTimestamp());
            writer.newLine();

            for (Object[] row : data) {
                writer.write(table.encrypt(join(",",row),masterPassword));

                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Błąd podczas zapisywania pliku: " + e.getMessage(), "Błąd", JOptionPane.ERROR_MESSAGE);
        }
    }

    private String join(String delimiter, Object[] elements) {
        StringJoiner joiner = new StringJoiner(delimiter);
        for (Object element : elements) {
            joiner.add(element == null ? "" : element.toString());
        }
        return joiner.toString();
    }

    public void updateTimestamp() {
        timestampLabel.setText("Odszyfrowano: " + getCurrentTimestamp());
    }

    private String getCurrentTimestamp() {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return now.format(formatter);
    }

    public void setTable(Table table) {
        this.table = table;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public void setMasterPassword(String masterPassword) {
        this.masterPassword = masterPassword;
    }
}