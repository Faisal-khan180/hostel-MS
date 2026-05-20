package ui;

import dao.*;
import javax.swing.*;
import java.awt.*;

public class DashboardPanel extends JPanel {
    public DashboardPanel() {
        setLayout(new BorderLayout());
        setBackground(new Color(241, 245, 249));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel header = new JLabel("📊 Dashboard");
        header.setFont(new Font("SansSerif", Font.BOLD, 24));
        header.setForeground(new Color(15, 23, 42));
        header.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        add(header, BorderLayout.NORTH);

        JPanel statsGrid = new JPanel(new GridLayout(2, 3, 15, 15));
        statsGrid.setOpaque(false);

        StudentDAO studentDAO = new StudentDAO();
        RoomDAO roomDAO = new RoomDAO();
        FeeDAO feeDAO = new FeeDAO();
        ComplaintDAO complaintDAO = new ComplaintDAO();

        statsGrid.add(createStatCard("Total Students", String.valueOf(studentDAO.getTotalStudents()), "👨‍🎓", new Color(56, 189, 248)));
        statsGrid.add(createStatCard("Available Rooms", String.valueOf(roomDAO.getAvailableCount()), "🚪", new Color(34, 197, 94)));
        statsGrid.add(createStatCard("Occupied Rooms", String.valueOf(roomDAO.getOccupiedCount()), "🏠", new Color(251, 146, 60)));
        statsGrid.add(createStatCard("Pending Fees", "₹" + String.format("%.0f", feeDAO.getTotalPendingFees()), "💰", new Color(239, 68, 68)));
        statsGrid.add(createStatCard("Collected Fees", "₹" + String.format("%.0f", feeDAO.getTotalCollected()), "✅", new Color(16, 185, 129)));
        statsGrid.add(createStatCard("Pending Complaints", String.valueOf(complaintDAO.getPendingCount()), "📝", new Color(168, 85, 247)));

        JPanel centerWrapper = new JPanel(new BorderLayout());
        centerWrapper.setOpaque(false);
        centerWrapper.add(statsGrid, BorderLayout.NORTH);
        add(centerWrapper, BorderLayout.CENTER);
    }

    private JPanel createStatCard(String title, String value, String icon, Color accentColor) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(226, 232, 240), 1),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)));

        JLabel iconLabel = new JLabel(icon);
        iconLabel.setFont(new Font("SansSerif", Font.PLAIN, 32));
        card.add(iconLabel, BorderLayout.WEST);

        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setOpaque(false);
        textPanel.setBorder(BorderFactory.createEmptyBorder(0, 15, 0, 0));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        titleLabel.setForeground(new Color(100, 116, 139));
        textPanel.add(titleLabel);

        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("SansSerif", Font.BOLD, 22));
        valueLabel.setForeground(accentColor);
        textPanel.add(valueLabel);

        card.add(textPanel, BorderLayout.CENTER);
        return card;
    }
}
