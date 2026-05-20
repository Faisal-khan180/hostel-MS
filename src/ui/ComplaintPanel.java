package ui;

import dao.ComplaintDAO;
import model.Complaint;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ComplaintPanel extends JPanel {
    private ComplaintDAO dao = new ComplaintDAO();
    private DefaultTableModel tableModel;
    private JTable table;
    private JTextField studentIdField;
    private JComboBox<String> categoryCombo;
    private JTextArea descArea;

    public ComplaintPanel() {
        setLayout(new BorderLayout());
        setBackground(new Color(241, 245, 249));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel header = new JLabel("📝 Complaint Management");
        header.setFont(new Font("SansSerif", Font.BOLD, 24));
        header.setForeground(new Color(15, 23, 42));
        add(header, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5); gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0; formPanel.add(new JLabel("Student ID:"), gbc);
        gbc.gridx = 1; studentIdField = new JTextField(10); formPanel.add(studentIdField, gbc);
        gbc.gridx = 2; formPanel.add(new JLabel("Category:"), gbc);
        gbc.gridx = 3; categoryCombo = new JComboBox<>(new String[]{"Electricity", "Water", "Maintenance", "Cleaning", "Other"});
        formPanel.add(categoryCombo, gbc);
        gbc.gridx = 0; gbc.gridy = 1; formPanel.add(new JLabel("Description:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 3; descArea = new JTextArea(3, 30); formPanel.add(new JScrollPane(descArea), gbc);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        btnPanel.setOpaque(false);
        JButton addBtn = new JButton("Submit Complaint"); addBtn.setBackground(new Color(34, 197, 94));
        addBtn.setForeground(Color.WHITE); addBtn.setFocusPainted(false);
        addBtn.addActionListener(e -> addComplaint());
        btnPanel.add(addBtn);

        JButton progressBtn = new JButton("Mark In Progress"); progressBtn.setBackground(new Color(251, 146, 60));
        progressBtn.setForeground(Color.WHITE); progressBtn.setFocusPainted(false);
        progressBtn.addActionListener(e -> updateStatus("In Progress"));
        btnPanel.add(progressBtn);

        JButton resolveBtn = new JButton("Resolve"); resolveBtn.setBackground(new Color(56, 189, 248));
        resolveBtn.setForeground(Color.WHITE); resolveBtn.setFocusPainted(false);
        resolveBtn.addActionListener(e -> updateStatus("Resolved"));
        btnPanel.add(resolveBtn);

        String[] cols = {"ID", "Student ID", "Category", "Description", "Status", "Created", "Resolved"};
        tableModel = new DefaultTableModel(cols, 0) { public boolean isCellEditable(int r, int c) { return false; } };
        table = new JTable(tableModel); table.setRowHeight(28);

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);
        topPanel.add(formPanel, BorderLayout.NORTH);
        topPanel.add(btnPanel, BorderLayout.SOUTH);

        JPanel center = new JPanel(new BorderLayout());
        center.setOpaque(false);
        center.add(topPanel, BorderLayout.NORTH);
        center.add(new JScrollPane(table), BorderLayout.CENTER);
        add(center, BorderLayout.CENTER);

        loadData();
    }

    private void loadData() {
        tableModel.setRowCount(0);
        for (Complaint c : dao.getAllComplaints()) {
            tableModel.addRow(new Object[]{c.getId(), c.getStudentId(), c.getCategory(), c.getDescription(), c.getStatus(), c.getCreatedAt(), c.getResolvedAt()});
        }
    }

    private void addComplaint() {
        Complaint c = new Complaint();
        c.setStudentId(studentIdField.getText()); c.setCategory((String)categoryCombo.getSelectedItem());
        c.setDescription(descArea.getText());
        if (dao.addComplaint(c)) { JOptionPane.showMessageDialog(this, "Complaint submitted!"); loadData(); }
    }

    private void updateStatus(String status) {
        int row = table.getSelectedRow(); if (row < 0) return;
        int id = (int) tableModel.getValueAt(row, 0);
        if (dao.updateStatus(id, status)) { JOptionPane.showMessageDialog(this, "Status updated!"); loadData(); }
    }
}
