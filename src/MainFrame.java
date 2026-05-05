import javax.swing.*;
import java.awt.*;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class MainFrame extends JFrame {
   private MenuBar menuBar;
   private Table table;
   private FileChoiceDialog fileChoiceDialog;
    boolean isNewFile;



    public MainFrame() {
        super("Menedżer haseł");

         menuBar = new MenuBar();
         table = new Table(menuBar);



         fileChoiceDialog = new FileChoiceDialog(this);
        fileChoiceDialog.setVisible(true);

         isNewFile = fileChoiceDialog.isNewFile();
        String filePath = null;
        String masterPassword = null;

        if (isNewFile) {
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setCurrentDirectory(new File("."));
            fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);

            int result = fileChooser.showSaveDialog(this);
            if (result == JFileChooser.APPROVE_OPTION) {
                filePath = fileChooser.getSelectedFile().getAbsolutePath();
                if (!filePath.endsWith(".csv")) {
                    filePath += ".csv";
                }
                masterPassword = JOptionPane.showInputDialog(this, "Podaj nowe hasło główne:");
                if (masterPassword != null && !masterPassword.isEmpty()) {
                    saveNewFile(filePath);
                } else {
                    JOptionPane.showMessageDialog(this, "Hasło główne nie może być puste.", "Błąd", JOptionPane.ERROR_MESSAGE);
                    System.exit(0);
                }
            } else {
                System.exit(0);
            }
        } else {
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setCurrentDirectory(new File("."));
            fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);

            int result = fileChooser.showOpenDialog(this);
            if (result == JFileChooser.APPROVE_OPTION) {
                filePath = fileChooser.getSelectedFile().getAbsolutePath();
                masterPassword = JOptionPane.showInputDialog(this, "Podaj hasło:");
                if (masterPassword != null) {
                    table.loadPasswords(filePath, masterPassword);
                }
            } else {
                System.exit(0);
            }
        }

        this.add(table.getPanel());
        menuBar.setTable(table);
        menuBar.setFilePath(filePath);
        menuBar.setMasterPassword(masterPassword);
        this.setJMenuBar(menuBar.mb);


        this.setSize(1000, 800);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        this.setVisible(true);
    }

    private void saveNewFile(String filePath) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            writer.write(timestamp);
            writer.newLine();
            String header = "Nazwa,Hasło,Kategoria,Login,Serwis";
            writer.write(header);
            writer.newLine();
            JOptionPane.showMessageDialog(this, "Nowy plik został utworzony: " + filePath);
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Błąd podczas tworzenia pliku: " + e.getMessage(), "Błąd", JOptionPane.ERROR_MESSAGE);
        }
    }

    class FileChoiceDialog extends JDialog {
        private JButton newFileButton;
        private JButton openFileButton;
        private boolean isNewFile;

        public FileChoiceDialog(JFrame parent) {
            super(parent, "Wybór pliku", true);
            setLayout(new FlowLayout());
            setSize(300, 150);
            setLocationRelativeTo(parent);

            newFileButton = new JButton("Utwórz nowy plik");
            openFileButton = new JButton("Otwórz istniejący plik");

            add(newFileButton);
            add(openFileButton);

            newFileButton.addActionListener(e -> {
                isNewFile = true;
                setVisible(false);
            });

            openFileButton.addActionListener(e -> {
                isNewFile = false;
                setVisible(false);
            });
        }

        public boolean isNewFile() {

            return isNewFile;
        }
    }
}





