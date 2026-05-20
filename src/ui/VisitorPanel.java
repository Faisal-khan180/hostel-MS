package ui;

import dao.VisitorDAO;
import model.Visitor;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class VisitorPanel extends JPanel {
    private VisitorDAO dao = new VisitorDAO();
    private DefaultTableModel tableModel;
    private JTable table;
    private JTextField nameField, phoneField, studentIdField, purposeField;

    public VisitorPanel() {
        setLayout(new BorderLayout());
        setBackground(new Color(241, 245, 249));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel header = new JLabel("👥 Visitor Management");
        header.setFont(new Font("SansSerif", Font.BOLD, 24));
        header.setForeground(new Color(15, 23, 42));
        add(header, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        formPanel.setOpaque(false);
        formPanel.add(new JLabel("Name:")); nameField = new JTextField(10); formPanel.add(nameField);
        formPanel.add(new JLabel("Phone:")); phoneField = new JTextField(10); formPanel.add(phoneField);
        formPanel.add(new JLabel("Student ID:")); studentIdField = new JTextField(8); formPanel.add(studentIdField);
        formPanel.add(new JLabel("Purpose:")); purposeField = new JTextField(12); formPanel.add(purposeField);

        JButton addBtn = new JButton("Log Entry"); addBtn.setBackground(new Color(34, 197, 94));
        addBtn.setForeground(Color.WHITE); addBtn.setFocusPainted(false);
        addBtn.addActionListener(e -> logEntry());
        formPanel.add(addBtn);

        JButton exitBtn = new JButton("Mark Exit"); exitBtn.setBackground(new Color(251, 146, 60));
        exitBtn.setForeground(Color.WHITE); exitBtn.setFocusPainted(false);
        exitBtn.addActionListener(e -> markExit());
        formPanel.add(exitBtn);

        String[] cols = {"ID", "Name", "Phone", "Student ID", "Date", "Entry", "Exit", "Purpose"};
        tableModel = new DefaultTableModel(cols, 0) { public boolean isCellEditable(int r, int c) { return false; } };
        table = new JTable(tableModel); table.setRowHeight(28);

        JPanel center = new JPanel(new BorderLayout());
        center.setOpaque(false);
        center.add(formPanel, BorderLayout.NORTH);
        center.add(new JScrollPane(table), BorderLayout.CENTER);
        add(center, BorderLayout.CENTER);

        loadData();
    }

    private void loadData() {
        tableModel.setRowCount(0);
        for (Visitor v : dao.getAllVisitors()) {
            tableModel.addRow(new Object[]{v.getId(), v.getVisitorName(), v.getPhone(), v.getStudentId(),
                v.getVisitDate(), v.getEntryTime(), v.getExitTime(), v.getPurpose()});
        }
    }

    private void logEntry() {
        Visitor v = new Visitor();
        v.setVisitorName(nameField.getText()); v.setPhone(phoneField.getText());
        v.setStudentId(studentIdField.getText()); v.setPurpose(purposeField.getText());
        if (dao.addVisitor(v)) { JOptionPane.showMessageDialog(this, "Visitor logged!"); loadData(); }
    }

    private void markExit() {
        int row = table.getSelectedRow(); if (row < 0) return;
        int id = (int) tableModel.getValueAt(row, 0);
        if (dao.markExit(id)) { JOptionPane.showMessageDialog(this, "Exit recorded!"); loadData(); }
    }
}
