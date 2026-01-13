package view;

import session.UserSession;
import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    public MainFrame() {

        if (!UserSession.isLogin()) {
            new LoginFrame().setVisible(true);
            dispose();
            return;
        }

        setTitle("Dashboard Absensi");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLayout(new BorderLayout());

        JPanel header = new JPanel(new BorderLayout());
        header.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        JLabel lblUser = new JLabel("Login sebagai: " + UserSession.getUsername());
        lblUser.setFont(new Font("Arial", Font.BOLD, 14));

        JButton btnLogout = new JButton("Logout");

        header.add(lblUser, BorderLayout.WEST);
        header.add(btnLogout, BorderLayout.EAST);

        DashboardPanel dashboardPanel = new DashboardPanel();
        AbsensiPanel absensiPanel = new AbsensiPanel(dashboardPanel);

        JSplitPane splitPane = new JSplitPane(
                JSplitPane.VERTICAL_SPLIT,
                dashboardPanel,
                absensiPanel
        );

        splitPane.setResizeWeight(0.45); 
        splitPane.setDividerSize(8);
        splitPane.setBorder(null);

        add(header, BorderLayout.NORTH);
        add(splitPane, BorderLayout.CENTER);

        btnLogout.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(
                this,
                "Yakin ingin logout?",
                "Logout",
                JOptionPane.YES_NO_OPTION
            );
            if (confirm == JOptionPane.YES_OPTION) {
                UserSession.clear();
                new LoginFrame().setVisible(true);
                dispose();
            }
        });

        setVisible(true);
    }
}
