package com.mycompany.education;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginFrame extends JFrame {
    private CardLayout cardLayout;
    private JPanel rightPanel;

    public LoginFrame() {
        setTitle("E D U S P H E R E");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        ElegantBackgroundPanel leftPanel = new ElegantBackgroundPanel();
        leftPanel.setPreferredSize(new Dimension(850, getHeight()));
        add(leftPanel, BorderLayout.CENTER);

        cardLayout = new CardLayout();
        rightPanel = new JPanel(cardLayout);
        rightPanel.setPreferredSize(new Dimension(500, getHeight()));
        rightPanel.setBackground(Color.WHITE);
        add(rightPanel, BorderLayout.EAST);

        rightPanel.add(createLoginPanel(), "Login");
        rightPanel.add(createSignupPanel(), "Signup");
    }

    class ElegantBackgroundPanel extends JPanel {
        double angle = 0;
        public ElegantBackgroundPanel() {
            Timer timer = new Timer(40, e -> {
                angle += 0.02;
                repaint();
            });
            timer.start();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            g2d.setColor(new Color(240, 244, 248));
            g2d.fillRect(0, 0, getWidth(), getHeight());

            int cx = getWidth() / 2;
            int cy = getHeight() / 2;
            
            g2d.setColor(new Color(0, 150, 160, 25));
            g2d.fillOval(cx - 200 + (int)(Math.sin(angle)*50), cy - 250 + (int)(Math.cos(angle)*50), 500, 500);
            g2d.setColor(new Color(0, 150, 160, 15));
            g2d.fillOval(cx - 300 - (int)(Math.sin(angle)*30), cy - 100 - (int)(Math.cos(angle)*30), 600, 600);

            g2d.setColor(new Color(18, 24, 38));
            g2d.setFont(new Font("Segoe UI", Font.BOLD, 75));
            g2d.drawString("E D U S P H E R E", 100, cy - 30);
            
            g2d.setColor(new Color(0, 140, 158));
            g2d.setFont(new Font("Segoe UI", Font.BOLD, 26));
            g2d.drawString("Premium Academic Management System", 105, cy + 20);
        }
    }

    class SleekMascotPanel extends JPanel {
        boolean hiding = false;
        int mouseX = 0, mouseY = 0;

        public SleekMascotPanel() {
            setOpaque(false);
            Timer eyeTimer = new Timer(20, e -> {
                PointerInfo pi = MouseInfo.getPointerInfo();
                if (pi != null) {
                    Point p = pi.getLocation();
                    SwingUtilities.convertPointFromScreen(p, this);
                    mouseX = p.x; mouseY = p.y;
                    repaint();
                }
            });
            eyeTimer.start();
        }

        public void setHiding(boolean hide) { this.hiding = hide; repaint(); }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int w = getWidth(), h = getHeight();
            
            g2d.setColor(Color.WHITE);
            g2d.fillOval(w/2 - 45, h/2 - 45, 90, 90);
            g2d.setColor(new Color(0, 140, 158));
            g2d.setStroke(new BasicStroke(4));
            g2d.drawOval(w/2 - 45, h/2 - 45, 90, 90);

            if (hiding) {
                g2d.drawLine(w/2 - 20, h/2, w/2 + 20, h/2);
            } else {
                int lx = w/2 - 18, ly = h/2 - 5;
                double angleL = Math.atan2(mouseY - ly, mouseX - lx);
                int distL = Math.min(6, (int)Math.hypot(mouseX - lx, mouseY - ly) / 10);
                int pxL = lx + (int)(Math.cos(angleL) * distL);
                int pyL = ly + (int)(Math.sin(angleL) * distL);

                int rx = w/2 + 18, ry = h/2 - 5;
                double angleR = Math.atan2(mouseY - ry, mouseX - rx);
                int distR = Math.min(6, (int)Math.hypot(mouseX - rx, mouseY - ry) / 10);
                int pxR = rx + (int)(Math.cos(angleR) * distR);
                int pyR = ry + (int)(Math.sin(angleR) * distR);

                g2d.setColor(new Color(240, 244, 248));
                g2d.fillOval(w/2 - 30, h/2 - 15, 24, 24);
                g2d.fillOval(w/2 + 6, h/2 - 15, 24, 24);

                g2d.setColor(new Color(0, 140, 158));
                g2d.fillOval(pxL - 6, pyL - 6, 12, 12);
                g2d.fillOval(pxR - 6, pyR - 6, 12, 12);
            }
        }
    }

    private JPanel createLoginPanel() {
        JPanel panel = new JPanel(null);
        panel.setBackground(Color.WHITE);

        SleekMascotPanel mascot = new SleekMascotPanel();
        mascot.setBounds(200, 60, 100, 100);
        panel.add(mascot);

        JLabel titleLabel = new JLabel("System Login");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
        titleLabel.setForeground(new Color(18, 24, 38));
        titleLabel.setBounds(155, 170, 300, 40);
        panel.add(titleLabel);

        JTextField userField = createTextField(panel, "Username", 260);
        JPasswordField passField = createPasswordField(panel, "Password", 340);

        passField.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) { mascot.setHiding(true); }
            public void focusLost(FocusEvent e) { mascot.setHiding(false); }
        });

        JButton loginBtn = createButton("LOGIN", 430);
        panel.add(loginBtn);

        JLabel switchToSignup = new JLabel("New to Edusphere? Register here");
        switchToSignup.setFont(new Font("Segoe UI", Font.BOLD, 14));
        switchToSignup.setForeground(new Color(100, 116, 139));
        switchToSignup.setBounds(140, 500, 250, 20);
        switchToSignup.setCursor(new Cursor(Cursor.HAND_CURSOR));
        panel.add(switchToSignup);

        loginBtn.addActionListener(e -> {
            String[] result = DatabaseHelper.loginUser(userField.getText().trim(), new String(passField.getPassword()).trim());
            if (result != null) {
                if (result[0].equals("doctor")) new DoctorFrame(result[1]).setVisible(true);
                else if (result[0].equals("student")) new StudentFrame(result[1]).setVisible(true);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Username or Password!", "Authentication Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        switchToSignup.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) { cardLayout.show(rightPanel, "Signup"); }
            public void mouseEntered(MouseEvent e) { switchToSignup.setForeground(new Color(0, 140, 158)); }
            public void mouseExited(MouseEvent e) { switchToSignup.setForeground(new Color(100, 116, 139)); }
        });

        return panel;
    }

    private JPanel createSignupPanel() {
        JPanel panel = new JPanel(null);
        panel.setBackground(Color.WHITE);

        SleekMascotPanel mascot = new SleekMascotPanel();
        mascot.setBounds(200, 20, 100, 100);
        panel.add(mascot);

        JLabel titleLabel = new JLabel("Create Account");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
        titleLabel.setForeground(new Color(18, 24, 38));
        titleLabel.setBounds(140, 120, 300, 40);
        panel.add(titleLabel);

        JTextField nameField = createTextField(panel, "Full Name", 190);
        JTextField userField = createTextField(panel, "Username", 270);
        JPasswordField passField = createPasswordField(panel, "Password", 350);
        
        passField.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) { mascot.setHiding(true); }
            public void focusLost(FocusEvent e) { mascot.setHiding(false); }
        });

        JComboBox<String> roleCombo = new JComboBox<>(new String[]{"student", "doctor"});
        roleCombo.setFont(new Font("Segoe UI", Font.BOLD, 16));
        roleCombo.setBackground(Color.WHITE);
        roleCombo.setForeground(new Color(18, 24, 38));
        roleCombo.setBounds(80, 420, 340, 45);
        panel.add(roleCombo);

        JButton signupBtn = createButton("CREATE ACCOUNT", 490);
        panel.add(signupBtn);

        JLabel switchToLogin = new JLabel("Account exists? Return to Login");
        switchToLogin.setFont(new Font("Segoe UI", Font.BOLD, 14));
        switchToLogin.setForeground(new Color(100, 116, 139));
        switchToLogin.setBounds(140, 560, 250, 20);
        switchToLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));
        panel.add(switchToLogin);

       signupBtn.addActionListener(e -> {
            String newName = nameField.getText().trim();
            String newUser = userField.getText().trim();
            String newPass = new String(passField.getPassword()).trim();
            String role = roleCombo.getSelectedItem().toString();
            
            if (newUser.isEmpty() || newPass.isEmpty() || newName.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (role.equals("doctor") && !newName.toLowerCase().startsWith("dr.")) {
                newName = "Dr. " + newName;
            }

            if (DatabaseHelper.registerUser(newUser, newPass, role, newName)) {
                JOptionPane.showMessageDialog(this, "Account Registered Successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                nameField.setText(""); userField.setText(""); passField.setText("");
                cardLayout.show(rightPanel, "Login");
            } else {
                JOptionPane.showMessageDialog(this, "Registration Failed! Please check database connection.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        switchToLogin.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) { cardLayout.show(rightPanel, "Login"); }
            public void mouseEntered(MouseEvent e) { switchToLogin.setForeground(new Color(0, 140, 158)); }
            public void mouseExited(MouseEvent e) { switchToLogin.setForeground(new Color(100, 116, 139)); }
        });

        return panel;
    }

    private JTextField createTextField(JPanel panel, String placeholder, int y) {
        JLabel label = new JLabel(placeholder);
        label.setForeground(new Color(71, 85, 105));
        label.setFont(new Font("Segoe UI", Font.BOLD, 13));
        label.setBounds(80, y - 22, 200, 20);
        panel.add(label);

        JTextField field = new JTextField();
        field.setBounds(80, y, 340, 45);
        field.setBackground(Color.WHITE); 
        field.setForeground(new Color(18, 24, 38));
        field.setFont(new Font("Segoe UI", Font.BOLD, 14));
        field.setCaretColor(new Color(0, 140, 158));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(203, 213, 225), 2),
            BorderFactory.createEmptyBorder(5, 15, 5, 15)
        ));
        
        field.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) { field.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(0, 140, 158), 2), BorderFactory.createEmptyBorder(5, 15, 5, 15))); }
            public void focusLost(FocusEvent e) { field.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(203, 213, 225), 2), BorderFactory.createEmptyBorder(5, 15, 5, 15))); }
        });
        panel.add(field);
        return field;
    }

    private JPasswordField createPasswordField(JPanel panel, String placeholder, int y) {
        JLabel label = new JLabel(placeholder);
        label.setForeground(new Color(71, 85, 105));
        label.setFont(new Font("Segoe UI", Font.BOLD, 13));
        label.setBounds(80, y - 22, 200, 20);
        panel.add(label);

        JPasswordField field = new JPasswordField();
        field.setBounds(80, y, 340, 45);
        field.setBackground(Color.WHITE);
        field.setForeground(new Color(18, 24, 38));
        field.setFont(new Font("Segoe UI", Font.BOLD, 14));
        field.setCaretColor(new Color(0, 140, 158));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(203, 213, 225), 2),
            BorderFactory.createEmptyBorder(5, 15, 5, 15)
        ));

        field.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) { field.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(0, 140, 158), 2), BorderFactory.createEmptyBorder(5, 15, 5, 15))); }
            public void focusLost(FocusEvent e) { field.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(203, 213, 225), 2), BorderFactory.createEmptyBorder(5, 15, 5, 15))); }
        });
        panel.add(field);
        return field;
    }

    private JButton createButton(String text, int y) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btn.setBounds(80, y, 340, 48);
        btn.setBackground(new Color(0, 140, 158));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { btn.setBackground(new Color(0, 115, 130)); }
            public void mouseExited(MouseEvent e) { btn.setBackground(new Color(0, 140, 158)); }
        });
        return btn;
    }
}