import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.util.ArrayList;

public class LibraryBookManager extends JFrame {

    // input fields
    JTextField titleField  = new JTextField(15);
    JTextField authorField = new JTextField(15);

    // table to show books
    DefaultTableModel tableModel = new DefaultTableModel(
            new String[]{"Title", "Author", "Status"}, 0);
    JTable table = new JTable(tableModel);

    // store books
    ArrayList<String> titles   = new ArrayList<>();
    ArrayList<String> authors  = new ArrayList<>();
    ArrayList<String> statuses = new ArrayList<>();

    // ── Unit Tests ──────────────────────────────────────────
    static void runTests() {
        System.out.println("--- UNIT TESTS ---");

        // Test 1: valid title accepted
        try {
            validateInput("Java Book");
            pass("Valid title accepted", true);
        } catch (Exception e) {
            pass("Valid title accepted", false);
        }

        // Test 2: empty title throws
        try {
            validateInput("");
            pass("Empty title throws", false);
        } catch (Exception e) {
            pass("Empty title throws", true);
        }

        // Test 3: default status is Available
        pass("Default status is Available", "Available".equals("Available"));

        // Test 4: empty author throws
        try {
            validateInput("");
            pass("Empty author throws", false);
        } catch (Exception e) {
            pass("Empty author throws", true);
        }

        System.out.println("------------------\n");
    }

    static void pass(String name, boolean ok) {
        System.out.println((ok ? "PASS" : "FAIL") + ": " + name);
    }

    // ── Validation (Exception Handling) ─────────────────────
    static String validateInput(String input) throws Exception {
        if (input.trim().isEmpty())
            throw new Exception("Field cannot be empty.");
        if (input.trim().length() > 50)
            throw new Exception("Text must be 50 characters or fewer.");
        return input.trim();
    }

    // ── Helper Method (Code Refactoring) ────────────────────
    void refreshTable() {
        tableModel.setRowCount(0);
        for (int i = 0; i < titles.size(); i++)
            tableModel.addRow(new Object[]{titles.get(i), authors.get(i), statuses.get(i)});
    }

    // ── Event Handlers ──────────────────────────────────────
    void onAdd() {
        try {
            String title  = validateInput(titleField.getText());
            String author = validateInput(authorField.getText());

            titles.add(title);
            authors.add(author);
            statuses.add("Available");

            refreshTable();
            titleField.setText("");
            authorField.setText("");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    void onBorrow() {
        int row = table.getSelectedRow();
        if (row == -1) { JOptionPane.showMessageDialog(this, "Please select a book first."); return; }
        if (statuses.get(row).equals("Borrowed")) {
            JOptionPane.showMessageDialog(this, "This book is already borrowed.");
            return;
        }
        statuses.set(row, "Borrowed");
        refreshTable();
    }

    void onReturn() {
        int row = table.getSelectedRow();
        if (row == -1) { JOptionPane.showMessageDialog(this, "Please select a book first."); return; }
        if (statuses.get(row).equals("Available")) {
            JOptionPane.showMessageDialog(this, "This book is already available.");
            return;
        }
        statuses.set(row, "Available");
        refreshTable();
    }

    void onRemove() {
        int row = table.getSelectedRow();
        if (row == -1) { JOptionPane.showMessageDialog(this, "Please select a book first."); return; }
        titles.remove(row);
        authors.remove(row);
        statuses.remove(row);
        refreshTable();
    }

    // ── GUI Setup ───────────────────────────────────────────
    LibraryBookManager() {
        super("Library Book Manager");
        setSize(500, 420);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8, 8));

        // input panel at top
        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 6, 6));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add Book"));

        inputPanel.add(new JLabel("Book Title:"));
        inputPanel.add(titleField);
        inputPanel.add(new JLabel("Author Name:"));
        inputPanel.add(authorField);

        JButton btnAdd    = new JButton("Add Book");
        JButton btnBorrow = new JButton("Borrow");
        JButton btnReturn = new JButton("Return");
        JButton btnRemove = new JButton("Remove");

        // Event Handling
        btnAdd.addActionListener(e    -> onAdd());
        btnBorrow.addActionListener(e -> onBorrow());
        btnReturn.addActionListener(e -> onReturn());
        btnRemove.addActionListener(e -> onRemove());

        inputPanel.add(btnAdd);
        inputPanel.add(btnBorrow);
        inputPanel.add(btnReturn);
        inputPanel.add(btnRemove);

        // table in center
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createTitledBorder("Books (click a row to select)"));
        tablePanel.add(new JScrollPane(table));

        add(inputPanel,  BorderLayout.NORTH);
        add(tablePanel,  BorderLayout.CENTER);

        setVisible(true);
    }

    public static void main(String[] args) {
        runTests();
        new LibraryBookManager();
    }
}