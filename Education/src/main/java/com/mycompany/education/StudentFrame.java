package com.mycompany.education;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class StudentFrame extends JFrame {
    private JPanel mainContent;
    private CardLayout cardLayout;
    private String studentName;

    public StudentFrame(String name) {
        this.studentName = (name != null) ? name : "Student";
        setTitle("E D U S P H E R E - Student Portal");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(245, 247, 250));

        JPanel sidebar = new JPanel(null);
        sidebar.setPreferredSize(new Dimension(280, getHeight()));
        sidebar.setBackground(new Color(18, 24, 38));
        add(sidebar, BorderLayout.WEST);

        JLabel logo = new JLabel("EDUSPHERE");
        logo.setFont(new Font("Segoe UI", Font.BOLD, 26));
        logo.setForeground(Color.WHITE);
        logo.setBounds(30, 40, 250, 30);
        sidebar.add(logo);

        JLabel subLogo = new JLabel("Student Portal");
        subLogo.setFont(new Font("Segoe UI", Font.BOLD, 14));
        subLogo.setForeground(new Color(0, 173, 181));
        subLogo.setBounds(32, 70, 200, 20);
        sidebar.add(subLogo);

        cardLayout = new CardLayout();
        mainContent = new JPanel(cardLayout);
        mainContent.setBackground(new Color(245, 247, 250));
        add(mainContent, BorderLayout.CENTER);

        mainContent.add(createDashboardPanel(), "Dash");
        mainContent.add(createEnrollPanel(), "Enroll");
        mainContent.add(createGradesPanel(), "Grades");

        JButton btnDash = createSidebarBtn("Overview", 150);
        JButton btnEnroll = createSidebarBtn("Enroll Courses", 210);
        JButton btnGrades = createSidebarBtn("My Grades", 270);
        JButton btnLogout = createSidebarBtn("Logout", 650);
        btnLogout.setForeground(new Color(239, 68, 68));

        btnDash.addActionListener(e -> cardLayout.show(mainContent, "Dash"));
        btnEnroll.addActionListener(e -> {
            mainContent.add(createEnrollPanel(), "Enroll_Refresh");
            cardLayout.show(mainContent, "Enroll_Refresh");
        });
        btnGrades.addActionListener(e -> {
            mainContent.add(createGradesPanel(), "Grades_Refresh");
            cardLayout.show(mainContent, "Grades_Refresh");
        });
        btnLogout.addActionListener(e -> { new LoginFrame().setVisible(true); dispose(); });

        sidebar.add(btnDash); sidebar.add(btnEnroll); sidebar.add(btnGrades); sidebar.add(btnLogout);
    }

    private JPanel createDashboardPanel() {
        JPanel panel = new JPanel(new BorderLayout(20, 20));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        JLabel header = new JLabel("Welcome, " + studentName);
        header.setFont(new Font("Segoe UI", Font.BOLD, 36));
        header.setForeground(new Color(18, 24, 38));
        panel.add(header, BorderLayout.NORTH);

        return panel;
    }

    private JPanel createEnrollPanel() {
        JPanel panel = new JPanel(new BorderLayout(20, 20));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        JLabel header = new JLabel("Available Courses from Database");
        header.setFont(new Font("Segoe UI", Font.BOLD, 32));
        header.setForeground(new Color(18, 24, 38));
        panel.add(header, BorderLayout.NORTH);

        JTable table = new JTable(DatabaseHelper.getAvailableCourses());
        table.setRowHeight(45);
        table.setFont(new Font("Segoe UI", Font.BOLD, 14));
        table.setBackground(Color.WHITE);
        table.setSelectionBackground(new Color(0, 140, 158));
        table.setSelectionForeground(Color.WHITE);
        
        table.getTableHeader().setBackground(new Color(18, 24, 38));
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 15));
        table.getTableHeader().setOpaque(true);
        
        JScrollPane scroll = new JScrollPane(table);
        scroll.getViewport().setBackground(Color.WHITE);
        panel.add(scroll, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.setOpaque(false);
        
        JButton enrollBtn = new JButton("Enroll in Selected Course");
        enrollBtn.setBackground(new Color(0, 140, 158));
        enrollBtn.setForeground(Color.WHITE);
        enrollBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        enrollBtn.setPreferredSize(new Dimension(250, 50));
        enrollBtn.setFocusPainted(false);
        
        enrollBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if(row == -1) {
                JOptionPane.showMessageDialog(this, "Please select a course first.");
                return;
            }
            String code = table.getValueAt(row, 0).toString();
            if (DatabaseHelper.enrollStudent(studentName, code)) {
                JOptionPane.showMessageDialog(this, "Successfully Enrolled in DB!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Failed to enroll. Maybe already enrolled?", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        bottomPanel.add(enrollBtn);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        return panel;
    }

    // -- تصميم لوحة الدرجات للسماح بانسحاب الطالب (Drop Course) --
    private JPanel createGradesPanel() {
        JPanel panel = new JPanel(new BorderLayout(20, 20));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        JLabel header = new JLabel("My Enrolled Courses");
        header.setFont(new Font("Segoe UI", Font.BOLD, 32));
        header.setForeground(new Color(18, 24, 38));
        panel.add(header, BorderLayout.NORTH);

        JTable table = new JTable(DatabaseHelper.getStudentGrades(studentName));
        table.setRowHeight(45);
        table.setFont(new Font("Segoe UI", Font.BOLD, 14));
        table.setBackground(Color.WHITE);
        table.setEnabled(true); // تفعيل الجدول عشان نقدر نحدد كورس للحذف
        table.setSelectionBackground(new Color(239, 68, 68)); // لون أحمر للتنبيه
        table.setSelectionForeground(Color.WHITE);
        
        table.getTableHeader().setBackground(new Color(18, 24, 38));
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 15));
        table.getTableHeader().setOpaque(true);
        
        JScrollPane scroll = new JScrollPane(table);
        scroll.getViewport().setBackground(Color.WHITE);
        panel.add(scroll, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.setOpaque(false);
        
        JButton dropBtn = new JButton("Drop Selected Course");
        dropBtn.setBackground(new Color(239, 68, 68));
        dropBtn.setForeground(Color.WHITE);
        dropBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        dropBtn.setPreferredSize(new Dimension(250, 50));
        dropBtn.setFocusPainted(false);
        
        dropBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if(row == -1) {
                JOptionPane.showMessageDialog(this, "Please select a course to drop.", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }
            String courseName = table.getValueAt(row, 0).toString();
            int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to drop '" + courseName + "'?", "Confirm Drop", JOptionPane.YES_NO_OPTION);
            
            if (confirm == JOptionPane.YES_OPTION) {
                if (DatabaseHelper.dropCourse(studentName, courseName)) {
                    JOptionPane.showMessageDialog(this, "Course dropped successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    table.setModel(DatabaseHelper.getStudentGrades(studentName)); // تحديث الجدول فوراً
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to drop course.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        bottomPanel.add(dropBtn);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        return panel;
    }

    private JButton createSidebarBtn(String text, int y) {
        JButton btn = new JButton(text);
        btn.setBounds(0, y, 280, 55);
        btn.setBackground(new Color(18, 24, 38));
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setBorder(BorderFactory.createEmptyBorder(0, 40, 0, 0));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { btn.setBackground(new Color(30, 41, 59)); }
            public void mouseExited(MouseEvent e) { btn.setBackground(new Color(18, 24, 38)); }
        });
        return btn;
    }
}