import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import javax.swing.table.JTableHeader;

public class OneWeekExpenseTracker {
    private JFrame inputFrame;
    private JTextField nameField, amountField;
    private JComboBox<String> dayComboBox;
    private ArrayList<Expense> expenseList;
    private ExpenseSummaryFrame summaryFrame;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                OneWeekExpenseTracker window = new OneWeekExpenseTracker();
                window.inputFrame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public OneWeekExpenseTracker() {
        expenseList = new ArrayList<>();
        summaryFrame = new ExpenseSummaryFrame(expenseList);
        initializeInputFrame();
    }

    private void initializeInputFrame() {
        // Input Frame setup
        inputFrame = new JFrame("Expense Entry");
        inputFrame.setBounds(100, 100, 500, 400); // Increased size
        inputFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Background Panel with Image and Low Transparency
        JPanel backgroundPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                // Draw background image with low transparency
                ImageIcon imageIcon = new ImageIcon("C:\\Users\\Harshith Kumar\\OneDrive\\Documents\\my_documents\\JAVAMINIPROJECT\\calc.jpg");
                Image image = imageIcon.getImage();
                g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.3f)); // 30% opacity
                g2d.drawImage(image, 0, 0, getWidth(), getHeight(), this);
                // Draw dark overlay for better readability
                g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.7f)); // 70% opacity
                g2d.setColor(new Color(0, 0, 0)); // Black overlay
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        backgroundPanel.setLayout(null);
        inputFrame.setContentPane(backgroundPanel);

        // Font Style
        Font font = new Font("Segoe UI", Font.PLAIN, 14);

        // Title
        JLabel lblTitle = new JLabel("Add an Expense");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblTitle.setForeground(Color.WHITE); // White text
        lblTitle.setBounds(180, 20, 150, 25); // Adjusted position
        backgroundPanel.add(lblTitle);

        // Expense Name
        JLabel lblExpenseName = new JLabel("Expense Name:");
        lblExpenseName.setFont(font);
        lblExpenseName.setForeground(Color.WHITE);
        lblExpenseName.setBounds(50, 80, 100, 25); // Adjusted position
        backgroundPanel.add(lblExpenseName);

        nameField = new JTextField();
        nameField.setFont(font);
        nameField.setBounds(180, 80, 250, 25); // Adjusted position and size
        nameField.setBackground(Color.BLACK);
        nameField.setForeground(Color.WHITE);
        nameField.setCaretColor(Color.WHITE); // White cursor
        nameField.setBorder(BorderFactory.createLineBorder(Color.ORANGE, 1));
        backgroundPanel.add(nameField);

        // Amount
        JLabel lblAmount = new JLabel("Amount:");
        lblAmount.setFont(font);
        lblAmount.setForeground(Color.WHITE);
        lblAmount.setBounds(50, 130, 100, 25); // Adjusted position
        backgroundPanel.add(lblAmount);

        amountField = new JTextField();
        amountField.setFont(font);
        amountField.setBounds(180, 130, 250, 25); // Adjusted position and size
        amountField.setBackground(Color.BLACK);
        amountField.setForeground(Color.WHITE);
        amountField.setCaretColor(Color.WHITE); // White cursor
        amountField.setBorder(BorderFactory.createLineBorder(Color.ORANGE, 1));
        backgroundPanel.add(amountField);

        // Day Selection
        JLabel lblDayOfWeek = new JLabel("Select Day:");
        lblDayOfWeek.setFont(font);
        lblDayOfWeek.setForeground(Color.WHITE);
        lblDayOfWeek.setBounds(50, 180, 100, 25); // Adjusted position
        backgroundPanel.add(lblDayOfWeek);

        String[] days = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};
        dayComboBox = new JComboBox<>(days);
        dayComboBox.setFont(font);
        dayComboBox.setBounds(180, 180, 250, 25); // Adjusted position and size
        dayComboBox.setBackground(Color.BLACK);
        dayComboBox.setForeground(Color.WHITE);
        dayComboBox.setBorder(BorderFactory.createLineBorder(Color.ORANGE, 1));
        backgroundPanel.add(dayComboBox);

        // Add Expense Button
        JButton btnAdd = new JButton("Add Expense");
        btnAdd.setFont(font);
        btnAdd.setBounds(180, 230, 120, 30); // Adjusted position
        btnAdd.setBackground(Color.BLACK);
        btnAdd.setForeground(Color.WHITE);
        btnAdd.setBorder(BorderFactory.createLineBorder(Color.ORANGE, 1));
        btnAdd.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btnAdd.setBackground(Color.ORANGE);
                btnAdd.setForeground(Color.BLACK);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                btnAdd.setBackground(Color.BLACK);
                btnAdd.setForeground(Color.WHITE);
            }
        });
        backgroundPanel.add(btnAdd);

        // Open Summary Window
        JButton btnViewSummary = new JButton("View Summary");
        btnViewSummary.setFont(font);
        btnViewSummary.setBounds(180, 280, 120, 30); // Adjusted position
        btnViewSummary.setBackground(Color.BLACK);
        btnViewSummary.setForeground(Color.WHITE);
        btnViewSummary.setBorder(BorderFactory.createLineBorder(Color.ORANGE, 1));
        btnViewSummary.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btnViewSummary.setBackground(Color.ORANGE);
                btnViewSummary.setForeground(Color.BLACK);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                btnViewSummary.setBackground(Color.BLACK);
                btnViewSummary.setForeground(Color.WHITE);
            }
        });
        backgroundPanel.add(btnViewSummary);

        // Button Actions
        btnAdd.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addExpense();
            }
        });

        btnViewSummary.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                summaryFrame.updateTable(); // Refresh summary window
                summaryFrame.setVisible(true);
            }
        });
    }

    private void addExpense() {
        String name = nameField.getText();
        String amountStr = amountField.getText();
        String selectedDay = (String) dayComboBox.getSelectedItem();

        if (name.isEmpty() || amountStr.isEmpty()) {
            JOptionPane.showMessageDialog(inputFrame, "Please enter both fields.");
            return;
        }

        try {
            double amount = Double.parseDouble(amountStr);
            Expense expense = new Expense(selectedDay, name, amount);
            expenseList.add(expense);

            JOptionPane.showMessageDialog(inputFrame, "Expense Added Successfully!");

            // Clear fields
            nameField.setText("");
            amountField.setText("");

            // Update Summary Frame
            summaryFrame.updateTable();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(inputFrame, "Invalid amount format. Please enter a valid number.");
        }
    }

    // Expense class
    static class Expense {
        private String day;
        private String name;
        private double amount;

        public Expense(String day, String name, double amount) {
            this.day = day;
            this.name = name;
            this.amount = amount;
        }

        public String getDay() { return day; }
        public String getName() { return name; }
        public double getAmount() { return amount; }
    }
}

// Separate class for the summary interface
class ExpenseSummaryFrame extends JFrame {
    private JTable table;
    private DefaultTableModel model;
    private JLabel lblTotalWeekExpense;
    private ArrayList<OneWeekExpenseTracker.Expense> expenseList;

    public ExpenseSummaryFrame(ArrayList<OneWeekExpenseTracker.Expense> expenses) {
        this.expenseList = expenses;
        initialize();
    }

    private void initialize() {
        setTitle("Expense Summary");
        setBounds(550, 100, 500, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Background Panel with Image and Low Transparency
        JPanel backgroundPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                // Draw background image with low transparency
                ImageIcon imageIcon = new ImageIcon("C:\\Ash-C++\\JAVA\\calc.jpg");
                Image image = imageIcon.getImage();
                g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.3f)); // 30% opacity
                g2d.drawImage(image, 0, 0, getWidth(), getHeight(), this);
                // Draw dark overlay for better readability
                g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.7f)); // 70% opacity
                g2d.setColor(new Color(0, 0, 0)); // Black overlay
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        backgroundPanel.setLayout(null);
        setContentPane(backgroundPanel);

        // Font Style
        Font font = new Font("Segoe UI", Font.PLAIN, 14);

        // Title
        JLabel lblTitle = new JLabel("Expense Summary");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setBounds(160, 10, 200, 25);
        backgroundPanel.add(lblTitle);

        // Table Setup
        model = new DefaultTableModel();
        model.addColumn("Day");
        model.addColumn("Expense Name");
        model.addColumn("Amount");

        table = new JTable(model);
        table.setFont(font);
        table.setBackground(Color.BLACK);
        table.setForeground(Color.WHITE);
        table.setBorder(BorderFactory.createLineBorder(Color.ORANGE, 1));
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(20, 50, 450, 200);
        backgroundPanel.add(scrollPane);

        // Total Expense Label (Centered)
        lblTotalWeekExpense = new JLabel("Total Expense for the Week: ₹0.00", SwingConstants.CENTER);
        lblTotalWeekExpense.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblTotalWeekExpense.setForeground(Color.WHITE);
        lblTotalWeekExpense.setBounds(20, 270, 450, 25); // Span the entire width
        backgroundPanel.add(lblTotalWeekExpense);

        // Close Button
        JButton btnClose = new JButton("Close");
        btnClose.setFont(font);
        btnClose.setBounds(190, 320, 100, 30);
        btnClose.setBackground(Color.BLACK);
        btnClose.setForeground(Color.WHITE);
        btnClose.setBorder(BorderFactory.createLineBorder(Color.ORANGE, 1));
        btnClose.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btnClose.setBackground(Color.ORANGE);
                btnClose.setForeground(Color.BLACK);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                btnClose.setBackground(Color.BLACK);
                btnClose.setForeground(Color.WHITE);
            }
        });
        backgroundPanel.add(btnClose);

        btnClose.addActionListener(e -> setVisible(false));
    }

    public void updateTable() {
        model.setRowCount(0); // Clear table before updating

        double totalForWeek = 0;
        for (OneWeekExpenseTracker.Expense expense : expenseList) {
            model.addRow(new Object[]{expense.getDay(), expense.getName(), expense.getAmount()});
            totalForWeek += expense.getAmount();
        }

        lblTotalWeekExpense.setText("Total Expense for the Week: ₹" + String.format("%.2f", totalForWeek));
    }
}