package com.taskmate;

import java.awt.Color;
import java.awt.Font;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.JOptionPane;

public class MyProfileFrame extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;

    private JTextField txtName;
    private JTextField txtEmail;
    private JTextField txtUsername;
    private JTextField txtRole;

    private final Color PRIMARY = new Color(35, 55, 100);
    private final Color WHITE = Color.WHITE;
    private final Color LIGHT = new Color(240, 243, 250);

    public static void main(String[] args) {

        EventQueue.invokeLater(() -> {
            MyProfileFrame frame = new MyProfileFrame();
            frame.setVisible(true);
        });
    }

    public MyProfileFrame() {

        setTitle("TaskMate - My Profile");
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

        JLabel lblTitle = new JLabel("My Profile");
        lblTitle.setForeground(WHITE);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 30));
        lblTitle.setBounds(40, 25, 300, 40);

        header.add(lblTitle);

        JLabel lblSubtitle = new JLabel("Manage your personal information");
        lblSubtitle.setForeground(WHITE);
        lblSubtitle.setFont(new Font("Arial", Font.PLAIN, 15));
        lblSubtitle.setBounds(40, 70, 350, 25);

        header.add(lblSubtitle);

        // PROFILE CARD

        JPanel profileCard = new JPanel();
        profileCard.setBackground(WHITE);
        profileCard.setLayout(null);
        profileCard.setBounds(170, 150, 550, 340);

        contentPane.add(profileCard);

        // PROFILE ICON

        JLabel lblIcon = new JLabel("USER");
        lblIcon.setHorizontalAlignment(JLabel.CENTER);
        lblIcon.setForeground(WHITE);
        lblIcon.setBackground(PRIMARY);
        lblIcon.setOpaque(true);
        lblIcon.setFont(new Font("Arial", Font.BOLD, 20));
        lblIcon.setBounds(225, 20, 100, 60);

        profileCard.add(lblIcon);

        // NAME

        JLabel lblName = new JLabel("Full Name");
        lblName.setFont(new Font("Arial", Font.BOLD, 14));
        lblName.setBounds(50, 105, 120, 25);

        profileCard.add(lblName);

        txtName = new JTextField("TaskMate User");
        txtName.setFont(new Font("Arial", Font.PLAIN, 14));
        txtName.setBounds(180, 105, 300, 30);
        txtName.setEditable(false);

        profileCard.add(txtName);

        // EMAIL

        JLabel lblEmail = new JLabel("Email");
        lblEmail.setFont(new Font("Arial", Font.BOLD, 14));
        lblEmail.setBounds(50, 150, 120, 25);

        profileCard.add(lblEmail);

        txtEmail = new JTextField("user@taskmate.com");
        txtEmail.setFont(new Font("Arial", Font.PLAIN, 14));
        txtEmail.setBounds(180, 150, 300, 30);
        txtEmail.setEditable(false);

        profileCard.add(txtEmail);

        // USERNAME

        JLabel lblUsername = new JLabel("Username");
        lblUsername.setFont(new Font("Arial", Font.BOLD, 14));
        lblUsername.setBounds(50, 195, 120, 25);

        profileCard.add(lblUsername);

        txtUsername = new JTextField("taskmateuser");
        txtUsername.setFont(new Font("Arial", Font.PLAIN, 14));
        txtUsername.setBounds(180, 195, 300, 30);
        txtUsername.setEditable(false);

        profileCard.add(txtUsername);

        // ROLE

        JLabel lblRole = new JLabel("Role");
        lblRole.setFont(new Font("Arial", Font.BOLD, 14));
        lblRole.setBounds(50, 240, 120, 25);

        profileCard.add(lblRole);

        txtRole = new JTextField("Member");
        txtRole.setFont(new Font("Arial", Font.PLAIN, 14));
        txtRole.setBounds(180, 240, 300, 30);
        txtRole.setEditable(false);

        profileCard.add(txtRole);

        // EDIT BUTTON

        JButton btnEdit = new JButton("Edit Profile");
        btnEdit.setBounds(180, 290, 140, 35);
        btnEdit.setBackground(PRIMARY);
        btnEdit.setForeground(WHITE);
        btnEdit.setFont(new Font("Arial", Font.BOLD, 13));
        btnEdit.setFocusPainted(false);

        profileCard.add(btnEdit);

        // BACK BUTTON

        JButton btnBack = new JButton("Back to Dashboard");
        btnBack.setBounds(350, 290, 160, 35);
        btnBack.setBackground(LIGHT);
        btnBack.setForeground(PRIMARY);
        btnBack.setFont(new Font("Arial", Font.BOLD, 13));
        btnBack.setFocusPainted(false);

        profileCard.add(btnBack);

        // EDIT ACTION

        btnEdit.addActionListener(e -> {

            txtName.setEditable(true);
            txtEmail.setEditable(true);
            txtUsername.setEditable(true);

            JOptionPane.showMessageDialog(
                this,
                "You can now edit your profile!"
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
