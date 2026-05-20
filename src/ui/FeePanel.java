package ui;

import dao.FeeDAO;
import model.Fee;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class FeePanel extends JPanel {
    private FeeDAO dao = new FeeDAO();
    private DefaultTableModel tableModel;
    private JTable table;
    private JTextField studentIdField, amountField, dueDateField;
    private JComboBox<String> feeTypeCombo;

    public FeePanel() {
        setLayout(new BorderLayout());
        setBackground(new Color(241, 245, 249));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel header = new JLabel("💰 Fee Management");
        header.setFont(new Font("SansSerif", Font.BOLD, 24));
        header.setForeground(new Color(15, 23, 42));
        add(header, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        formPanel.setOpaque(false);
        formPanel.add(new JLabel("Student ID:"));
        studentIdField = new JTextField(10); formPanel.add(studentIdField);
        formPanel.add(new JLabel("Type:"));
        feeTypeCombo = new JComboBox<>(new String[]{"Hostel", "Mess", "Late Fee"}); formPanel.add(feeTypeCombo);
        formPanel.add(new JLabel("Amount:"));
        amountField = new JTextField(8); formPanel.add(amountField);
        formPanel.add(new JLabel("Due Date (YYYY-MM-DD):"));
        dueDateField = new JTextField(10); formPanel.add(dueDateField);

        JButton addBtn = new JButton("Add Fee"); addBtn.setBackground(new Color(34, 197, 94));
        addBtn.setForeground(Color.WHITE); addBtn.setFocusPainted(false);
        addBtn.addActionListener(e -> addFee());
        formPanel.add(addBtn);

        JButton paidBtn = new JButton("Mark Paid"); paidBtn.setBackground(new Color(56, 189, 248));
        paidBtn.setForeground(Color.WHITE); paidBtn.setFocusPainted(false);
        paidBtn.addActionListener(e -> markPaid());
        formPanel.add(paidBtn);

        String[] cols = {"ID", "Student ID", "Type", "Amount", "Due Date", "Paid Date", "Status"};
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
        for (Fee f : dao.getAllFees()) {
            tableModel.addRow(new Object[]{f.getId(), f.getStudentId(), f.getFeeType(), f.getAmount(), f.getDueDate(), f.getPaidDate(), f.getStatus()});
        }
    }

    private void addFee() {
        Fee f = new Fee();
        f.setStudentId(studentIdField.getText()); f.setFeeType((String)feeTypeCombo.getSelectedItem());
        f.setAmount(Double.parseDouble(amountField.getText())); f.setDueDate(dueDateField.getText());
        f.setStatus("Unpaid");
        if (dao.addFee(f)) { JOptionPane.showMessageDialog(this, "Fee added!"); loadData(); }
    }

    private void markPaid() {
        int row = table.getSelectedRow(); if (row < 0) return;
        int id = (int) tableModel.getValueAt(row, 0);
        if (dao.markAsPaid(id)) { JOptionPane.showMessageDialog(this, "Marked as paid!"); loadData(); }
    }
}
