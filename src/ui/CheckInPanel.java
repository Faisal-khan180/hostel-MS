package ui;

import dao.CheckInDAO;
import dao.RoomDAO;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class CheckInPanel extends JPanel {
    private CheckInDAO dao = new CheckInDAO();
    private RoomDAO roomDAO = new RoomDAO();
    private DefaultTableModel tableModel;
    private JTable table;
    private JTextField studentIdField, roomField;

    public CheckInPanel() {
        setLayout(new BorderLayout());
        setBackground(new Color(241, 245, 249));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel header = new JLabel("📋 Check-In / Check-Out");
        header.setFont(new Font("SansSerif", Font.BOLD, 24));
        header.setForeground(new Color(15, 23, 42));
        add(header, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        formPanel.setOpaque(false);
        formPanel.add(new JLabel("Student ID:"));
        studentIdField = new JTextField(12); formPanel.add(studentIdField);
        formPanel.add(new JLabel("Room No:"));
        roomField = new JTextField(8); formPanel.add(roomField);

        JButton checkInBtn = new JButton("Check In"); checkInBtn.setBackground(new Color(34, 197, 94));
        checkInBtn.setForeground(Color.WHITE); checkInBtn.setFocusPainted(false);
        checkInBtn.addActionListener(e -> checkIn());
        formPanel.add(checkInBtn);

        JButton checkOutBtn = new JButton("Check Out"); checkOutBtn.setBackground(new Color(239, 68, 68));
        checkOutBtn.setForeground(Color.WHITE); checkOutBtn.setFocusPainted(false);
        checkOutBtn.addActionListener(e -> checkOut());
        formPanel.add(checkOutBtn);

        String[] cols = {"ID", "Student ID", "Name", "Room", "Check-In", "Check-Out", "Status"};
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
        for (Object[] row : dao.getAllRecords()) { tableModel.addRow(row); }
    }

    private void checkIn() {
        if (dao.checkIn(studentIdField.getText(), roomField.getText())) {
            roomDAO.incrementOccupied(roomField.getText());
            JOptionPane.showMessageDialog(this, "Checked in!"); loadData();
        }
    }

    private void checkOut() {
        int row = table.getSelectedRow(); if (row < 0) { JOptionPane.showMessageDialog(this, "Select a record"); return; }
        int id = (int) tableModel.getValueAt(row, 0);
        String room = dao.getRoomForCheckout(id);
        if (dao.checkOut(id)) {
            if (room != null) roomDAO.decrementOccupied(room);
            JOptionPane.showMessageDialog(this, "Checked out!"); loadData();
        }
    }
}
