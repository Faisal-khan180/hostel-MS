package ui;

import dao.MessDAO;
import model.MessPlan;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class MessPanel extends JPanel {
    private MessDAO dao = new MessDAO();
    private DefaultTableModel tableModel;
    private JTable table;
    private JTextField studentIdField, monthField, chargesField;
    private JComboBox<String> planCombo;

    public MessPanel() {
        setLayout(new BorderLayout());
        setBackground(new Color(241, 245, 249));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel header = new JLabel("🍽️ Mess Management");
        header.setFont(new Font("SansSerif", Font.BOLD, 24));
        header.setForeground(new Color(15, 23, 42));
        add(header, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        formPanel.setOpaque(false);
        formPanel.add(new JLabel("Student ID:")); studentIdField = new JTextField(8); formPanel.add(studentIdField);
        formPanel.add(new JLabel("Plan:"));
        planCombo = new JComboBox<>(new String[]{"Veg", "Non-Veg", "Special"}); formPanel.add(planCombo);
        formPanel.add(new JLabel("Month:")); monthField = new JTextField(10); formPanel.add(monthField);
        formPanel.add(new JLabel("Charges:")); chargesField = new JTextField(8); formPanel.add(chargesField);

        JButton addBtn = new JButton("Add Plan"); addBtn.setBackground(new Color(34, 197, 94));
        addBtn.setForeground(Color.WHITE); addBtn.setFocusPainted(false);
        addBtn.addActionListener(e -> addPlan());
        formPanel.add(addBtn);

        JButton deactivateBtn = new JButton("Deactivate"); deactivateBtn.setBackground(new Color(239, 68, 68));
        deactivateBtn.setForeground(Color.WHITE); deactivateBtn.setFocusPainted(false);
        deactivateBtn.addActionListener(e -> deactivate());
        formPanel.add(deactivateBtn);

        String[] cols = {"ID", "Student ID", "Plan", "Month", "Charges", "Status"};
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
        for (MessPlan m : dao.getAllMessPlans()) {
            tableModel.addRow(new Object[]{m.getId(), m.getStudentId(), m.getPlanType(), m.getMonth(), m.getCharges(), m.getStatus()});
        }
    }

    private void addPlan() {
        MessPlan m = new MessPlan();
        m.setStudentId(studentIdField.getText()); m.setPlanType((String)planCombo.getSelectedItem());
        m.setMonth(monthField.getText()); m.setCharges(Double.parseDouble(chargesField.getText())); m.setStatus("Active");
        if (dao.addMessPlan(m)) { JOptionPane.showMessageDialog(this, "Plan added!"); loadData(); }
    }

    private void deactivate() {
        int row = table.getSelectedRow(); if (row < 0) return;
        int id = (int) tableModel.getValueAt(row, 0);
        if (dao.updateStatus(id, "Inactive")) { JOptionPane.showMessageDialog(this, "Deactivated!"); loadData(); }
    }
}
