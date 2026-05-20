package ui;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    private JPanel contentPanel;
    private CardLayout cardLayout;

    public MainFrame() {
        setTitle("HostelHub - Hostel Management System");
        setSize(1200, 750);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());

        // Sidebar
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(new Color(15, 23, 42));
        sidebar.setPreferredSize(new Dimension(220, 0));
        sidebar.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));

        JLabel logo = new JLabel("🏨 HostelHub");
        logo.setFont(new Font("SansSerif", Font.BOLD, 20));
        logo.setForeground(new Color(56, 189, 248));
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);
        logo.setBorder(BorderFactory.createEmptyBorder(10, 10, 20, 0));
        sidebar.add(logo);

        String[] menuItems = {"Dashboard", "Students", "Rooms", "Check-In/Out", "Fees", "Visitors", "Mess", "Complaints"};
        String[] icons = {"📊", "👨‍🎓", "🚪", "📋", "💰", "👥", "🍽️", "📝"};

        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setBackground(new Color(241, 245, 249));

        contentPanel.add(new DashboardPanel(), "Dashboard");
        contentPanel.add(new StudentPanel(), "Students");
        contentPanel.add(new RoomPanel(), "Rooms");
        contentPanel.add(new CheckInPanel(), "Check-In/Out");
        contentPanel.add(new FeePanel(), "Fees");
        contentPanel.add(new VisitorPanel(), "Visitors");
        contentPanel.add(new MessPanel(), "Mess");
        contentPanel.add(new ComplaintPanel(), "Complaints");

        for (int i = 0; i < menuItems.length; i++) {
            JButton btn = createMenuButton(icons[i] + "  " + menuItems[i], menuItems[i]);
            sidebar.add(btn);
            sidebar.add(Box.createRigidArea(new Dimension(0, 5)));
        }

        sidebar.add(Box.createVerticalGlue());

        JButton logoutBtn = createMenuButton("🚪  Logout", null);
        logoutBtn.addActionListener(e -> {
            dispose();
            new LoginFrame().setVisible(true);
        });
        sidebar.add(logoutBtn);

        mainPanel.add(sidebar, BorderLayout.WEST);
        mainPanel.add(contentPanel, BorderLayout.CENTER);
        setContentPane(mainPanel);
    }

    private JButton createMenuButton(String text, String cardName) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("SansSerif", Font.PLAIN, 14));
        btn.setForeground(new Color(203, 213, 225));
        btn.setBackground(new Color(15, 23, 42));
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setMaximumSize(new Dimension(200, 40));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) { btn.setBackground(new Color(30, 41, 59)); }
            public void mouseExited(java.awt.event.MouseEvent e) { btn.setBackground(new Color(15, 23, 42)); }
        });

        if (cardName != null) {
            btn.addActionListener(e -> cardLayout.show(contentPanel, cardName));
        }
        return btn;
    }
}
