import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class EnhancedStudentRecordGUI extends JFrame {
    private JTextField rollField, nameField, deptField, marksField;
    private JTable studentTable;
    private DefaultTableModel tableModel;

    public EnhancedStudentRecordGUI() {
        setTitle("📘 Enhanced Student Record System");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Top input panel
        JPanel inputPanel = new JPanel(new GridLayout(2, 5, 10, 10));
        rollField = new JTextField();
        nameField = new JTextField();
        deptField = new JTextField();
        marksField = new JTextField();

        inputPanel.add(new JLabel("Roll No:"));
        inputPanel.add(new JLabel("Name:"));
        inputPanel.add(new JLabel("Department:"));
        inputPanel.add(new JLabel("Marks:"));
        inputPanel.add(new JLabel(""));

        inputPanel.add(rollField);
        inputPanel.add(nameField);
        inputPanel.add(deptField);
        inputPanel.add(marksField);

        JButton addBtn = new JButton("➕ Add");
        inputPanel.add(addBtn);

        // Center table panel
        String[] columns = {"Roll No", "Name", "Department", "Marks"};
        tableModel = new DefaultTableModel(columns, 0);
        studentTable = new JTable(tableModel);
        JScrollPane tableScroll = new JScrollPane(studentTable);

        // Bottom buttons panel
        JPanel buttonPanel = new JPanel();
        JButton loadBtn = new JButton("🔄 Load Records");
        JButton saveBtn = new JButton("💾 Save Records");
        JButton deleteBtn = new JButton("🗑️ Delete Selected");

        buttonPanel.add(loadBtn);
        buttonPanel.add(saveBtn);
        buttonPanel.add(deleteBtn);

        add(inputPanel, BorderLayout.NORTH);
        add(tableScroll, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        // Load existing data
        StudentRecordSystem.loadFromFile();
        refreshTable();

        // Button Actions
        addBtn.addActionListener(e -> {
            try {
                int roll = Integer.parseInt(rollField.getText());
                String name = nameField.getText();
                String dept = deptField.getText();
                double marks = Double.parseDouble(marksField.getText());

                for (Student s : StudentRecordSystem.students) {
                    if (s.roll == roll) {
                        JOptionPane.showMessageDialog(this, "❌ Roll number already exists!");
                        return;
                    }
                }

                Student s = new Student(roll, name, dept, marks);
                StudentRecordSystem.students.add(s);
                refreshTable();
                clearFields();
                JOptionPane.showMessageDialog(this, "✅ Student added!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "⚠️ Invalid input. Please check the fields.");
            }
        });

        saveBtn.addActionListener(e -> {
            StudentRecordSystem.saveToFile();
            JOptionPane.showMessageDialog(this, "✅ Records saved successfully!");
        });

        loadBtn.addActionListener(e -> {
            StudentRecordSystem.loadFromFile();
            refreshTable();
        });

        deleteBtn.addActionListener(e -> {
            int row = studentTable.getSelectedRow();
            if (row >= 0) {
                int roll = Integer.parseInt(studentTable.getValueAt(row, 0).toString());
                StudentRecordSystem.students.removeIf(s -> s.roll == roll);
                refreshTable();
                JOptionPane.showMessageDialog(this, "🗑️ Student deleted.");
            } else {
                JOptionPane.showMessageDialog(this, "⚠️ Please select a row to delete.");
            }
        });
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for (Student s : StudentRecordSystem.students) {
            tableModel.addRow(new Object[]{s.roll, s.name, s.dept, s.marks});
        }
    }

    private void clearFields() {
        rollField.setText("");
        nameField.setText("");
        deptField.setText("");
        marksField.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new EnhancedStudentRecordGUI().setVisible(true));
    }
}