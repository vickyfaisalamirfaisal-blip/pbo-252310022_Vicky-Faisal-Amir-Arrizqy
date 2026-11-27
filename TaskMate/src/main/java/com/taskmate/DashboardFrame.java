package com.taskmate;

import java.awt.EventQueue;
import java.awt.Color;
import java.awt.Font;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.border.EmptyBorder;

public class DashboardFrame extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;

    // Warna utama aplikasi
    private final Color PRIMARY_COLOR = new Color(35, 55, 100);
    private final Color WHITE_COLOR = Color.WHITE;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    DashboardFrame frame = new DashboardFrame();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * Create the frame.
     */
    public DashboardFrame() {

        // Pengaturan Window
        setTitle("TaskMate - Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 900, 600);
        setLocationRelativeTo(null);
        setResizable(false);

        // Main Panel
        contentPane = new JPanel();
        contentPane.setBackground(PRIMARY_COLOR);
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null);

        setContentPane(contentPane);

        // =========================
        // HEADER
        // =========================

        JLabel lblTitle = new JLabel("TaskMate");
        lblTitle.setForeground(WHITE_COLOR);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 32));
        lblTitle.setBounds(350, 40, 250, 45);

        contentPane.add(lblTitle);

        // =========================
        // WELCOME MESSAGE
        // =========================

        JLabel lblWelcome = new JLabel("Welcome To Your Dashboard!");
        lblWelcome.setForeground(WHITE_COLOR);
        lblWelcome.setFont(new Font("Arial", Font.PLAIN, 20));
        lblWelcome.setBounds(275, 130, 400, 35);

        contentPane.add(lblWelcome);

        // =========================
        // TOTAL TASKS
        // =========================

        JLabel lblTotal = new JLabel("TOTAL TASKS");
        lblTotal.setForeground(WHITE_COLOR);
        lblTotal.setFont(new Font("Arial", Font.BOLD, 18));
        lblTotal.setBounds(375, 200, 200, 30);

        contentPane.add(lblTotal);

        JLabel lblNumber = new JLabel("12");
        lblNumber.setForeground(WHITE_COLOR);
        lblNumber.setFont(new Font("Arial", Font.BOLD, 40));
        lblNumber.setBounds(415, 235, 100, 50);

        contentPane.add(lblNumber);

        // =========================
        // MY TASKS BUTTON
        // =========================

        JButton btnMyTasks = new JButton("My Tasks");
        btnMyTasks.setForeground(PRIMARY_COLOR);
        btnMyTasks.setBackground(WHITE_COLOR);
        btnMyTasks.setFont(new Font("Arial", Font.BOLD, 16));
        btnMyTasks.setBounds(350, 320, 200, 40);
        btnMyTasks.setFocusPainted(false);

        contentPane.add(btnMyTasks);

        // =========================
        // MY PROFILE BUTTON
        // =========================

        JButton btnProfile = new JButton("My Profile");
        btnProfile.setForeground(PRIMARY_COLOR);
        btnProfile.setBackground(WHITE_COLOR);
        btnProfile.setFont(new Font("Arial", Font.BOLD, 16));
        btnProfile.setBounds(350, 380, 200, 40);
        btnProfile.setFocusPainted(false);

        contentPane.add(btnProfile);

        // =========================
        // LOGOUT BUTTON
        // =========================

        JButton btnLogout = new JButton("Logout");
        btnLogout.setForeground(PRIMARY_COLOR);
        btnLogout.setBackground(WHITE_COLOR);
        btnLogout.setFont(new Font("Arial", Font.BOLD, 16));
        btnLogout.setBounds(350, 440, 200, 40);
        btnLogout.setFocusPainted(false);

        contentPane.add(btnLogout);

        // =========================
        // BUTTON ACTIONS
        // =========================

        btnLogout.addActionListener(e -> {
            dispose();
        });

        btnMyTasks.addActionListener(e -> {
            // Nanti kita hubungkan ke halaman My Tasks
        });

        btnProfile.addActionListener(e -> {
            // Nanti kita hubungkan ke halaman My Profile
        });

    }
}
