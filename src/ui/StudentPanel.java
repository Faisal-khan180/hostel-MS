package ui;

import dao.StudentDAO;
import model.Student;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class StudentPanel extends JPanel {
    private StudentDAO dao = new StudentDAO();
    private DefaultTableModel tableModel;
    private JTable table;
    private JTextField idField, nameField, courseField, contactField, addressField, idProofField, roomField, searchField;

    public StudentPanel() {
        setLayout(new BorderLayout());
        setBackground(new Color(241, 245, 249));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel header = new JLabel("👨‍🎓 Student Management");
        header.setFont(new Font("SansSerif", Font.BOLD, 24));
        header.setForeground(new Color(15, 23, 42));
        add(header, BorderLayout.NORTH);

        // Form Panel
        JPanel formPanel = new JPanel(new GridLayout(4, 4, 10, 10));
        formPanel.setOpaque(false);
        formPanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));

        idField = addFormField(formPanel, "Student ID:");
        idField.setEditable(false);
        idField.setText(dao.generateStudentId());
        nameField = addFormField(formPanel, "Name:");
        courseField = addFormField(formPanel, "Course:");
        contactField = addFormField(formPanel, "Contact:");
        addressField = addFormField(formPanel, "Address:");
        idProofField = addFormField(formPanel, "ID Proof:");
        roomField = addFormField(formPanel, "Room No:");
        searchField = addFormField(formPanel, "Search:");

        // Buttons
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        btnPanel.setOpaque(false);
        btnPanel.add(createButton("Add", new Color(34, 197, 94), e -> addStudent()));
        btnPanel.add(createButton("Update", new Color(56, 189, 248), e -> updateStudent()));
        btnPanel.add(createButton("Delete", new Color(239, 68, 68), e -> deleteStudent()));
        btnPanel.add(createButton("Clear", new Color(148, 163, 184), e -> clearForm()));
        btnPanel.add(createButton("Search", new Color(168, 85, 247), e -> searchStudents()));

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);
        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(btnPanel, BorderLayout.SOUTH);

        // Table
        String[] cols = {"ID", "Name", "Course", "Contact", "Address", "ID Proof", "Room"};
        tableModel = new DefaultTableModel(cols, 0) { public boolean isCellEditable(int r, int c) { return false; } };
        table = new JTable(tableModel);
        table.setRowHeight(28);
        table.setFont(new Font("SansSerif", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 13));
        table.getSelectionModel().addListSelectionListener(e -> fillForm());

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(226, 232, 240)));

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setOpaque(false);
        centerPanel.add(topPanel, BorderLayout.NORTH);
        centerPanel.add(scrollPane, BorderLayout.CENTER);
        add(centerPanel, BorderLayout.CENTER);

        loadData();
    }

    private JTextField addFormField(JPanel panel, String label) {
        JLabel l = new JLabel(label);
        l.setFont(new Font("SansSerif", Font.PLAIN, 13));
        panel.add(l);
        JTextField tf = new JTextField();
        tf.setFont(new Font("SansSerif", Font.PLAIN, 13));
        panel.add(tf);
        return tf;
    }

    private JButton createButton(String text, Color bg, java.awt.event.ActionListener al) {
        JButton btn = new JButton(text);
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("SansSerif", Font.BOLD, 12));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.addActionListener(al);
        return btn;
    }

    private void loadData() {
        tableModel.setRowCount(0);
        for (Student s : dao.getAllStudents()) {
            tableModel.addRow(new Object[]{s.getStudentId(), s.getName(), s.getCourse(), s.getContact(), s.getAddress(), s.getIdProof(), s.getRoomNumber()});
        }
    }

    private void addStudent() {
        Student s = new Student(idField.getText(), nameField.getText(), courseField.getText(),
            contactField.getText(), addressField.getText(), idProofField.getText(), roomField.getText());
        if (dao.addStudent(s)) {
            JOptionPane.showMessageDialog(this, "Student added successfully!");
            clearForm(); loadData();
        } else {
            JOptionPane.showMessageDialog(this, "Error adding student!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateStudent() {
        Student s = new Student(idField.getText(), nameField.getText(), courseField.getText(),
            contactField.getText(), addressField.getText(), idProofField.getText(), roomField.getText());
        if (dao.updateStudent(s)) {
            JOptionPane.showMessageDialog(this, "Student updated!"); loadData();
        } else {
            JOptionPane.showMessageDialog(this, "Error updating!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteStudent() {
        if (JOptionPane.showConfirmDialog(this, "Delete this student?", "Confirm", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            if (dao.deleteStudent(idField.getText())) {
                JOptionPane.showMessageDialog(this, "Deleted!"); clearForm(); loadData();
            }
        }
    }

    private void searchStudents() {
        tableModel.setRowCount(0);
        for (Student s : dao.searchStudents(searchField.getText())) {
            tableModel.addRow(new Object[]{s.getStudentId(), s.getName(), s.getCourse(), s.getContact(), s.getAddress(), s.getIdProof(), s.getRoomNumber()});
        }
    }

    private void fillForm() {
        int row = table.getSelectedRow();
        if (row >= 0) {
            idField.setText((String) tableModel.getValueAt(row, 0));
            nameField.setText((String) tableModel.getValueAt(row, 1));
            courseField.setText((String) tableModel.getValueAt(row, 2));
            contactField.setText((String) tableModel.getValueAt(row, 3));
            addressField.setText((String) tableModel.getValueAt(row, 4));
            idProofField.setText((String) tableModel.getValueAt(row, 5));
            roomField.setText((String) tableModel.getValueAt(row, 6));
        }
    }

    private void clearForm() {
        idField.setText(dao.generateStudentId());
        nameField.setText(""); courseField.setText(""); contactField.setText("");
        addressField.setText(""); idProofField.setText(""); roomField.setText(""); searchField.setText("");
        table.clearSelection(); loadData();
    }
}
