package com.taskmate;

import java.awt.Color;
import java.awt.Font;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JOptionPane;
import javax.swing.border.EmptyBorder;

public class SettingsFrame extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;

    private final Color PRIMARY = new Color(35, 55, 100);
    private final Color WHITE = Color.WHITE;
    private final Color LIGHT = new Color(240, 243, 250);

    public static void main(String[] args) {

        EventQueue.invokeLater(() -> {
            SettingsFrame frame = new SettingsFrame();
            frame.setVisible(true);
        });
    }

    public SettingsFrame() {

        setTitle("TaskMate - Settings");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);
        setResizable(false);

        // MAIN PANEL

        contentPane = new JPanel();
        contentPane.setBackground(LIGHT);
        contentPane.setLayout(null);
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

        setContentPane(contentPane);

        // HEADER

        JPanel header = new JPanel();
        header.setBackground(PRIMARY);
        header.setBounds(0, 0, 900, 120);
        header.setLayout(null);

        contentPane.add(header);

        JLabel lblTitle = new JLabel("Settings");
        lblTitle.setForeground(WHITE);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 30));
        lblTitle.setBounds(40, 25, 300, 40);

        header.add(lblTitle);

        JLabel lblSubtitle = new JLabel("Customize your TaskMate experience");
        lblSubtitle.setForeground(WHITE);
        lblSubtitle.setFont(new Font("Arial", Font.PLAIN, 15));
        lblSubtitle.setBounds(40, 70, 400, 25);

        header.add(lblSubtitle);

        // SETTINGS CARD

        JPanel settingsCard = new JPanel();
        settingsCard.setBackground(WHITE);
        settingsCard.setLayout(null);
        settingsCard.setBounds(150, 155, 600, 330);

        contentPane.add(settingsCard);

        // NOTIFICATION

        JLabel lblNotification = new JLabel("Notifications");
        lblNotification.setFont(new Font("Arial", Font.BOLD, 17));
        lblNotification.setForeground(PRIMARY);
        lblNotification.setBounds(40, 30, 250, 30);

        settingsCard.add(lblNotification);

        JLabel lblNotificationInfo = new JLabel(
            "Receive notifications about your tasks"
        );
        lblNotificationInfo.setFont(new Font("Arial", Font.PLAIN, 13));
        lblNotificationInfo.setForeground(Color.GRAY);
        lblNotificationInfo.setBounds(40, 60, 400, 25);

        settingsCard.add(lblNotificationInfo);

        JCheckBox chkNotification = new JCheckBox("Enable Notifications");
        chkNotification.setSelected(true);
        chkNotification.setBackground(WHITE);
        chkNotification.setFont(new Font("Arial", Font.PLAIN, 14));
        chkNotification.setBounds(40, 90, 250, 30);

        settingsCard.add(chkNotification);

        // DARK MODE

        JLabel lblDarkMode = new JLabel("Appearance");
        lblDarkMode.setFont(new Font("Arial", Font.BOLD, 17));
        lblDarkMode.setForeground(PRIMARY);
        lblDarkMode.setBounds(40, 145, 250, 30);

        settingsCard.add(lblDarkMode);

        JLabel lblDarkInfo = new JLabel(
            "Change the application appearance"
        );
        lblDarkInfo.setFont(new Font("Arial", Font.PLAIN, 13));
        lblDarkInfo.setForeground(Color.GRAY);
        lblDarkInfo.setBounds(40, 175, 400, 25);

        settingsCard.add(lblDarkInfo);

        JCheckBox chkDarkMode = new JCheckBox("Enable Dark Mode");
        chkDarkMode.setBackground(WHITE);
        chkDarkMode.setFont(new Font("Arial", Font.PLAIN, 14));
        chkDarkMode.setBounds(40, 205, 250, 30);

        settingsCard.add(chkDarkMode);

        // ABOUT BUTTON

        JButton btnAbout = new JButton("About TaskMate");
        btnAbout.setBackground(PRIMARY);
        btnAbout.setForeground(WHITE);
        btnAbout.setFont(new Font("Arial", Font.BOLD, 13));
        btnAbout.setBounds(40, 265, 160, 35);
        btnAbout.setFocusPainted(false);

        settingsCard.add(btnAbout);

        // BACK BUTTON

        JButton btnBack = new JButton("Back to Dashboard");
        btnBack.setBackground(WHITE);
        btnBack.setForeground(PRIMARY);
        btnBack.setFont(new Font("Arial", Font.BOLD, 13));
        btnBack.setBounds(650, 500, 200, 38);
        btnBack.setFocusPainted(false);

        contentPane.add(btnBack);

        // NOTIFICATION ACTION

        chkNotification.addActionListener(e -> {

            String message = chkNotification.isSelected()
                ? "Notifications Enabled!"
                : "Notifications Disabled!";

            JOptionPane.showMessageDialog(this, message);
        });

        // DARK MODE ACTION

        chkDarkMode.addActionListener(e -> {

            JOptionPane.showMessageDialog(
                this,
                "Dark Mode setting selected!"
            );
        });

        // ABOUT ACTION

        btnAbout.addActionListener(e -> {

            JOptionPane.showMessageDialog(
                this,
                "TaskMate\n\n"
                + "Task Management Application\n"
                + "Version 1.0\n"
                + "Manage Your Tasks Easily!"
            );
        });

        // BACK ACTION

        btnBack.addActionListener(e -> {

            DashboardFrame dashboard = new DashboardFrame();
            dashboard.setVisible(true);

            dispose();
        });
    }
}
