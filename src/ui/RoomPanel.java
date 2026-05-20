package ui;

import dao.RoomDAO;
import model.Room;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class RoomPanel extends JPanel {
    private RoomDAO dao = new RoomDAO();
    private DefaultTableModel tableModel;
    private JTable table;
    private JTextField roomNumField, capacityField, floorField;
    private JComboBox<String> typeCombo, statusCombo;

    public RoomPanel() {
        setLayout(new BorderLayout());
        setBackground(new Color(241, 245, 249));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel header = new JLabel("🚪 Room Management");
        header.setFont(new Font("SansSerif", Font.BOLD, 24));
        header.setForeground(new Color(15, 23, 42));
        add(header, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(3, 4, 10, 10));
        formPanel.setOpaque(false);
        formPanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));

        formPanel.add(new JLabel("Room No:"));
        roomNumField = new JTextField(); formPanel.add(roomNumField);
        formPanel.add(new JLabel("Type:"));
        typeCombo = new JComboBox<>(new String[]{"Single", "Double", "Triple"}); formPanel.add(typeCombo);
        formPanel.add(new JLabel("Capacity:"));
        capacityField = new JTextField(); formPanel.add(capacityField);
        formPanel.add(new JLabel("Floor:"));
        floorField = new JTextField(); formPanel.add(floorField);
        formPanel.add(new JLabel("Status:"));
        statusCombo = new JComboBox<>(new String[]{"Available", "Full", "Maintenance"}); formPanel.add(statusCombo);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        btnPanel.setOpaque(false);
        btnPanel.add(createBtn("Add Room", new Color(34, 197, 94), e -> addRoom()));
        btnPanel.add(createBtn("Update", new Color(56, 189, 248), e -> updateRoom()));
        btnPanel.add(createBtn("Delete", new Color(239, 68, 68), e -> deleteRoom()));
        btnPanel.add(createBtn("Clear", new Color(148, 163, 184), e -> clearForm()));

        String[] cols = {"Room No", "Type", "Capacity", "Occupied", "Floor", "Status"};
        tableModel = new DefaultTableModel(cols, 0) { public boolean isCellEditable(int r, int c) { return false; } };
        table = new JTable(tableModel);
        table.setRowHeight(28);
        table.getSelectionModel().addListSelectionListener(e -> fillForm());

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);
        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(btnPanel, BorderLayout.SOUTH);

        JPanel center = new JPanel(new BorderLayout());
        center.setOpaque(false);
        center.add(topPanel, BorderLayout.NORTH);
        center.add(new JScrollPane(table), BorderLayout.CENTER);
        add(center, BorderLayout.CENTER);

        loadData();
    }

    private JButton createBtn(String text, Color bg, java.awt.event.ActionListener al) {
        JButton b = new JButton(text); b.setBackground(bg); b.setForeground(Color.WHITE);
        b.setFocusPainted(false); b.setCursor(new Cursor(Cursor.HAND_CURSOR)); b.addActionListener(al); return b;
    }

    private void loadData() {
        tableModel.setRowCount(0);
        for (Room r : dao.getAllRooms()) {
            tableModel.addRow(new Object[]{r.getRoomNumber(), r.getRoomType(), r.getCapacity(), r.getOccupied(), r.getFloor(), r.getStatus()});
        }
    }

    private void addRoom() {
        Room r = new Room(roomNumField.getText(), (String)typeCombo.getSelectedItem(),
            Integer.parseInt(capacityField.getText()), 0, Integer.parseInt(floorField.getText()), (String)statusCombo.getSelectedItem());
        if (dao.addRoom(r)) { JOptionPane.showMessageDialog(this, "Room added!"); clearForm(); loadData(); }
    }

    private void updateRoom() {
        int row = table.getSelectedRow(); if (row < 0) return;
        Room r = new Room(roomNumField.getText(), (String)typeCombo.getSelectedItem(),
            Integer.parseInt(capacityField.getText()), (int)tableModel.getValueAt(row, 3),
            Integer.parseInt(floorField.getText()), (String)statusCombo.getSelectedItem());
        if (dao.updateRoom(r)) { JOptionPane.showMessageDialog(this, "Updated!"); loadData(); }
    }

    private void deleteRoom() {
        if (JOptionPane.showConfirmDialog(this, "Delete room?") == JOptionPane.YES_OPTION) {
            dao.deleteRoom(roomNumField.getText()); clearForm(); loadData();
        }
    }

    private void fillForm() {
        int row = table.getSelectedRow(); if (row < 0) return;
        roomNumField.setText((String)tableModel.getValueAt(row, 0));
        typeCombo.setSelectedItem(tableModel.getValueAt(row, 1));
        capacityField.setText(String.valueOf(tableModel.getValueAt(row, 2)));
        floorField.setText(String.valueOf(tableModel.getValueAt(row, 4)));
        statusCombo.setSelectedItem(tableModel.getValueAt(row, 5));
    }

    private void clearForm() {
        roomNumField.setText(""); capacityField.setText(""); floorField.setText("");
        typeCombo.setSelectedIndex(0); statusCombo.setSelectedIndex(0); table.clearSelection();
    }
}
