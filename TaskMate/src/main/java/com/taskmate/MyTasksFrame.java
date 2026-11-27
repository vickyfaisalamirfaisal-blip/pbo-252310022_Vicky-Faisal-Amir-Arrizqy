
package com.taskmate;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.border.EmptyBorder;

public class MyTasksFrame extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;
    private JTable table;
    private DefaultTableModel model;

    private final Color PRIMARY = new Color(35, 55, 100);
    private final Color WHITE = Color.WHITE;
    private final Color LIGHT = new Color(240, 243, 250);

    public MyTasksFrame() {

        setTitle("TaskMate - My Tasks");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);
        setResizable(false);

        contentPane = new JPanel();
        contentPane.setBackground(LIGHT);
        contentPane.setLayout(null);
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

        setContentPane(contentPane);

        // HEADER
        JPanel header = new JPanel();
        header.setBackground(PRIMARY);
        header.setBounds(0, 0, 900, 130);
        header.setLayout(null);
        contentPane.add(header);

        JLabel title = new JLabel("My Tasks");
        title.setForeground(WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 30));
        title.setBounds(40, 25, 300, 40);
        header.add(title);

        JLabel subtitle = new JLabel("Manage your daily activities");
        subtitle.setForeground(WHITE);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 15));
        subtitle.setBounds(40, 70, 350, 25);
        header.add(subtitle);

        // ADD TASK BUTTON
        JButton btnAdd = new JButton("+ Add Task");
        btnAdd.setBounds(700, 45, 150, 40);
        btnAdd.setBackground(WHITE);
        btnAdd.setForeground(PRIMARY);
        btnAdd.setFont(new Font("Arial", Font.BOLD, 14));
        btnAdd.setFocusPainted(false);
        header.add(btnAdd);

        // SECTION TITLE
        JLabel lblList = new JLabel("Task List");
        lblList.setFont(new Font("Arial", Font.BOLD, 22));
        lblList.setForeground(PRIMARY);
        lblList.setBounds(40, 155, 200, 35);
        contentPane.add(lblList);

        JLabel lblInfo = new JLabel("Manage and monitor your tasks here.");
        lblInfo.setFont(new Font("Arial", Font.PLAIN, 13));
        lblInfo.setForeground(Color.GRAY);
        lblInfo.setBounds(40, 190, 350, 25);
        contentPane.add(lblInfo);

        // TABLE
        String[] columns = {
            "Task Name", "Deadline", "Status"
        };

        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        model.addRow(new Object[]{
            "Complete Java Project", "28 Nov 2026", "In Progress"
        });

        model.addRow(new Object[]{
            "Study Database", "30 Nov 2026", "Pending"
        });

        model.addRow(new Object[]{
            "Finish UI Design", "02 Dec 2026", "Completed"
        });

        table = new JTable(model);
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.setRowHeight(40);
        table.setSelectionBackground(new Color(210, 220, 245));
        table.setSelectionForeground(Color.BLACK);

        table.getTableHeader().setFont(
            new Font("Arial", Font.BOLD, 14)
        );

        table.getTableHeader().setBackground(PRIMARY);
        table.getTableHeader().setForeground(WHITE);
        table.getTableHeader().setPreferredSize(new Dimension(0, 40));

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(40, 235, 810, 230);
        contentPane.add(scroll);

        // EDIT STATUS BUTTON
        JButton btnStatus = new JButton("Update Status");
        btnStatus.setBounds(40, 480, 160, 38);
        btnStatus.setBackground(PRIMARY);
        btnStatus.setForeground(WHITE);
        btnStatus.setFont(new Font("Arial", Font.BOLD, 13));
        btnStatus.setFocusPainted(false);
        contentPane.add(btnStatus);

        // DELETE BUTTON
        JButton btnDelete = new JButton("Delete Task");
        btnDelete.setBounds(215, 480, 140, 38);
        btnDelete.setBackground(new Color(190, 55, 55));
        btnDelete.setForeground(WHITE);
        btnDelete.setFont(new Font("Arial", Font.BOLD, 13));
        btnDelete.setFocusPainted(false);
        contentPane.add(btnDelete);

        // BACK BUTTON
        JButton btnBack = new JButton("Back to Dashboard");
        btnBack.setBounds(680, 480, 170, 38);
        btnBack.setBackground(WHITE);
        btnBack.setForeground(PRIMARY);
        btnBack.setFont(new Font("Arial", Font.BOLD, 13));
        btnBack.setFocusPainted(false);
        contentPane.add(btnBack);

        // ADD TASK ACTION
        btnAdd.addActionListener(e -> {

            JTextField taskName = new JTextField();
            JTextField deadline = new JTextField();

            Object[] fields = {
                "Task Name:", taskName,
                "Deadline:", deadline
            };

            int result = JOptionPane.showConfirmDialog(
                this,
                fields,
                "Add New Task",
                JOptionPane.OK_CANCEL_OPTION
            );

            if (result == JOptionPane.OK_OPTION) {

                String name = taskName.getText().trim();
                String date = deadline.getText().trim();

                if (name.isEmpty() || date.isEmpty()) {
                    JOptionPane.showMessageDialog(
                        this,
                        "Please fill in all fields!"
                    );
                } else {
                    model.addRow(new Object[]{
                        name, date, "Pending"
                    });
                }
            }
        });

        // DELETE TASK ACTION
        btnDelete.addActionListener(e -> {

            int row = table.getSelectedRow();

            if (row >= 0) {
                model.removeRow(row);
            } else {
                JOptionPane.showMessageDialog(
                    this,
                    "Please select a task first!"
                );
            }
        });

        // UPDATE STATUS ACTION
        btnStatus.addActionListener(e -> {

            int row = table.getSelectedRow();

            if (row >= 0) {

                String[] statuses = {
                    "Pending",
                    "In Progress",
                    "Completed"
                };

                String selected = (String) JOptionPane.showInputDialog(
                    this,
                    "Choose task status:",
                    "Update Status",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    statuses,
                    model.getValueAt(row, 2)
                );

                if (selected != null) {
                    model.setValueAt(selected, row, 2);
                }

            } else {
                JOptionPane.showMessageDialog(
                    this,
                    "Please select a task first!"
                );
            }
        });

        // BACK TO DASHBOARD
        btnBack.addActionListener(e -> {
            DashboardFrame dashboard = new DashboardFrame();
            dashboard.setVisible(true);
            dispose();
        });
    }

    public static void main(String[] args) {

        EventQueue.invokeLater(() -> {
            MyTasksFrame frame = new MyTasksFrame();
            frame.setVisible(true);
        });
    }
}
