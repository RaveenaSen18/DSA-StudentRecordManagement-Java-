import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class StudentRecordGUI extends JFrame {
    private JTextField rollField, nameField, deptField, marksField;
    private JTextArea displayArea;

    public StudentRecordGUI() {
        setTitle("Student Record System");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        rollField = new JTextField(10);
        nameField = new JTextField(10);
        deptField = new JTextField(10);
        marksField = new JTextField(10);
        displayArea = new JTextArea(10, 40);
        displayArea.setEditable(false);

        JButton addBtn = new JButton("Add Student");
        JButton showBtn = new JButton("Show All");

        add(new JLabel("Roll No:")); add(rollField);
        add(new JLabel("Name:")); add(nameField);
        add(new JLabel("Dept:")); add(deptField);
        add(new JLabel("Marks:")); add(marksField);
        add(addBtn); add(showBtn); add(new JScrollPane(displayArea));

        addBtn.addActionListener(e -> {
            int roll = Integer.parseInt(rollField.getText());
            String name = nameField.getText();
            String dept = deptField.getText();
            double marks = Double.parseDouble(marksField.getText());

            for (Student s : StudentRecordSystem.students) {
                if (s.roll == roll) {
                    JOptionPane.showMessageDialog(this, "Roll number already exists!");
                    return;
                }
            }

            Student s = new Student(roll, name, dept, marks);
            StudentRecordSystem.students.add(s);
            JOptionPane.showMessageDialog(this, "Student added!");
        });

        showBtn.addActionListener(e -> {
            displayArea.setText("");
            for (Student s : StudentRecordSystem.students) {
                displayArea.append("Roll: " + s.roll + ", Name: " + s.name +
                        ", Dept: " + s.dept + ", Marks: " + s.marks + "\n");
            }
        });
    }

    public static void main(String[] args) {
        StudentRecordSystem.loadFromFile();
        SwingUtilities.invokeLater(() -> new StudentRecordGUI().setVisible(true));
    }
}