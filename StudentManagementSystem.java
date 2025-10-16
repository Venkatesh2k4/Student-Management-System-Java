package Sourcecode;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class StudentManagementSystem extends JFrame {
    private JTextField nameField, ageField, courseField, gradeField, idField;
    private JTable table;
    private DefaultTableModel model;
    private StudentDAO dao = new StudentDAO();

    public StudentManagementSystem() {
        setTitle("Student Management System");
        setSize(700, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel panel = new JPanel(new GridLayout(6, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panel.add(new JLabel("ID (for Update/Delete):"));
        idField = new JTextField();
        panel.add(idField);

        panel.add(new JLabel("Name:"));
        nameField = new JTextField();
        panel.add(nameField);

        panel.add(new JLabel("Age:"));
        ageField = new JTextField();
        panel.add(ageField);

        panel.add(new JLabel("Course:"));
        courseField = new JTextField();
        panel.add(courseField);

        panel.add(new JLabel("Grade:"));
        gradeField = new JTextField();
        panel.add(gradeField);

        JButton addBtn = new JButton("Add");
        JButton updateBtn = new JButton("Update");
        JButton deleteBtn = new JButton("Delete");
        JButton viewBtn = new JButton("View All");

        panel.add(addBtn);
        panel.add(updateBtn);
        panel.add(deleteBtn);
        panel.add(viewBtn);

        add(panel, BorderLayout.NORTH);

        model = new DefaultTableModel(new String[]{"ID", "Name", "Age", "Course", "Grade"}, 0);
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        addBtn.addActionListener(e -> {
            dao.addStudent(new Student(nameField.getText(),
                    Integer.parseInt(ageField.getText()),
                    courseField.getText(),
                    gradeField.getText()));
            refreshTable();
        });

        updateBtn.addActionListener(e -> {
            int id = Integer.parseInt(idField.getText());
            dao.updateStudent(id, new Student(nameField.getText(),
                    Integer.parseInt(ageField.getText()),
                    courseField.getText(),
                    gradeField.getText()));
            refreshTable();
        });

        deleteBtn.addActionListener(e -> {
            int id = Integer.parseInt(idField.getText());
            dao.deleteStudent(id);
            refreshTable();
        });

        viewBtn.addActionListener(e -> refreshTable());
    }

    private void refreshTable() {
        model.setRowCount(0);
        List<Student> list = dao.getAllStudents();
        for (Student s : list) {
            model.addRow(new Object[]{s.getId(), s.getName(), s.getAge(), s.getCourse(), s.getGrade()});
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StudentManagementSystem().setVisible(true));
    }
}
