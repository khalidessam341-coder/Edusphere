package com.mycompany.education;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class DoctorFrame extends JFrame {
    private JPanel mainContent;
    private CardLayout cardLayout;
    private String doctorName;

    public DoctorFrame(String name) {
        this.doctorName = (name != null) ? name : "Professor";
        setTitle("E D U S P H E R E - Professor Portal");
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

        JLabel subLogo = new JLabel("Professor Portal");
        subLogo.setFont(new Font("Segoe UI", Font.BOLD, 14));
        subLogo.setForeground(new Color(0, 173, 181));
        subLogo.setBounds(32, 70, 200, 20);
        sidebar.add(subLogo);

        cardLayout = new CardLayout();
        mainContent = new JPanel(cardLayout);
        mainContent.setBackground(new Color(245, 247, 250));
        add(mainContent, BorderLayout.CENTER);

        mainContent.add(createDashboardPanel(), "Dash");
        mainContent.add(createCourseManagerPanel(), "Courses");
        mainContent.add(createGradeManagerPanel(), "Grades");
        mainContent.add(createChatbotPanel(), "Bot");

        JButton btnDash = createSidebarBtn("Overview", 150);
        JButton btnCourses = createSidebarBtn("Manage Courses", 210);
        JButton btnGrades = createSidebarBtn("Manage Grades", 270);
        JButton btnBot = createSidebarBtn("AI Assistant", 330);
        JButton btnLogout = createSidebarBtn("Logout", 650);
        btnLogout.setForeground(new Color(239, 68, 68));

        btnDash.addActionListener(e -> cardLayout.show(mainContent, "Dash"));
        btnCourses.addActionListener(e -> {
            mainContent.add(createCourseManagerPanel(), "Courses_Refresh");
            cardLayout.show(mainContent, "Courses_Refresh");
        });
        btnGrades.addActionListener(e -> {
            mainContent.add(createGradeManagerPanel(), "Grades_Refresh");
            cardLayout.show(mainContent, "Grades_Refresh");
        });
        btnBot.addActionListener(e -> cardLayout.show(mainContent, "Bot"));
        btnLogout.addActionListener(e -> { new LoginFrame().setVisible(true); dispose(); });

        sidebar.add(btnDash); sidebar.add(btnCourses); sidebar.add(btnGrades); sidebar.add(btnBot); sidebar.add(btnLogout);
    }

    private JPanel createDashboardPanel() {
        JPanel panel = new JPanel(new BorderLayout(20, 20));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        JLabel header = new JLabel("Welcome, " + doctorName);
        header.setFont(new Font("Segoe UI", Font.BOLD, 36));
        header.setForeground(new Color(18, 24, 38));
        panel.add(header, BorderLayout.NORTH);

        JPanel statsPanel = new JPanel(new GridLayout(1, 3, 25, 0));
        statsPanel.setOpaque(false);
        statsPanel.add(createStatCard("Total Students", "Active"));
        statsPanel.add(createStatCard("System Status", "Online"));
        statsPanel.add(createStatCard("Database", "Connected"));
        panel.add(statsPanel, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createStatCard(String title, String value) {
        JPanel card = new JPanel(new GridLayout(2, 1));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(203, 213, 225), 2),
            BorderFactory.createEmptyBorder(30, 30, 30, 30)
        ));
        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleLabel.setForeground(new Color(71, 85, 105));
        JLabel valLabel = new JLabel(value, SwingConstants.CENTER);
        valLabel.setFont(new Font("Segoe UI", Font.BOLD, 40));
        valLabel.setForeground(new Color(0, 140, 158));
        card.add(titleLabel); card.add(valLabel);
        return card;
    }

    // -- التصميم الجديد بالكامل للوحة إدارة الكورسات (إضافة + حذف) --
    private JPanel createCourseManagerPanel() {
        JPanel panel = new JPanel(new BorderLayout(20, 20));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        JLabel header = new JLabel("Manage My Courses");
        header.setFont(new Font("Segoe UI", Font.BOLD, 32));
        header.setForeground(new Color(18, 24, 38));
        panel.add(header, BorderLayout.NORTH);

        JTable table = new JTable(DatabaseHelper.getDoctorCourses(doctorName));
        table.setRowHeight(40);
        table.setFont(new Font("Segoe UI", Font.BOLD, 14));
        table.setBackground(Color.WHITE);
        table.setSelectionBackground(new Color(239, 68, 68)); // لون أحمر للتحديد تحذيراً للحذف
        table.setSelectionForeground(Color.WHITE);
        
        table.getTableHeader().setBackground(new Color(18, 24, 38));
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 15));
        table.getTableHeader().setOpaque(true);
        
        JScrollPane scroll = new JScrollPane(table);
        scroll.getViewport().setBackground(Color.WHITE);
        panel.add(scroll, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout(20, 10));
        bottomPanel.setOpaque(false);

        JPanel addForm = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        addForm.setBackground(Color.WHITE);
        addForm.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(203, 213, 225), 2),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));

        JTextField tName = new JTextField(15); tName.setFont(new Font("Segoe UI", Font.BOLD, 14));
        JTextField tCode = new JTextField(8); tCode.setFont(new Font("Segoe UI", Font.BOLD, 14));
        JTextField tMax = new JTextField(5); tMax.setFont(new Font("Segoe UI", Font.BOLD, 14));
        JButton addBtn = new JButton("Publish New Course");
        addBtn.setBackground(new Color(0, 140, 158)); addBtn.setForeground(Color.WHITE);
        addBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        addBtn.setFocusPainted(false);
        
        addForm.add(new JLabel("Name:")); addForm.add(tName);
        addForm.add(new JLabel("Code:")); addForm.add(tCode);
        addForm.add(new JLabel("Max Seats:")); addForm.add(tMax);
        addForm.add(addBtn);

        JButton delBtn = new JButton("Delete Selected Course");
        delBtn.setBackground(new Color(239, 68, 68));
        delBtn.setForeground(Color.WHITE);
        delBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        delBtn.setPreferredSize(new Dimension(200, 45));
        delBtn.setFocusPainted(false);

        bottomPanel.add(addForm, BorderLayout.CENTER);
        bottomPanel.add(delBtn, BorderLayout.EAST);

        panel.add(bottomPanel, BorderLayout.SOUTH);

        addBtn.addActionListener(e -> {
            try {
                int max = Integer.parseInt(tMax.getText().trim());
                if(DatabaseHelper.addCourse(tName.getText().trim(), tCode.getText().trim(), max, doctorName)) {
                    JOptionPane.showMessageDialog(this, "Course Added Successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    tName.setText(""); tCode.setText(""); tMax.setText("");
                    table.setModel(DatabaseHelper.getDoctorCourses(doctorName));
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to add course. Code might already exist.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch(Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid Max Students number.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        delBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if(row == -1) {
                JOptionPane.showMessageDialog(this, "Please select a course to delete.", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }
            String code = table.getValueAt(row, 0).toString();
            int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this course and drop all enrolled students?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                if(DatabaseHelper.deleteCourse(code, doctorName)) {
                    JOptionPane.showMessageDialog(this, "Course deleted successfully.");
                    table.setModel(DatabaseHelper.getDoctorCourses(doctorName));
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to delete course.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        return panel;
    }

    private JPanel createGradeManagerPanel() {
        JPanel panel = new JPanel(new BorderLayout(20, 20));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        JLabel header = new JLabel("Manage Enrolled Students");
        header.setFont(new Font("Segoe UI", Font.BOLD, 32));
        header.setForeground(new Color(18, 24, 38));
        panel.add(header, BorderLayout.NORTH);

        JTable table = new JTable(DatabaseHelper.getDoctorStudents(doctorName));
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

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        bottomPanel.setOpaque(false);
        
        JLabel selectLabel = new JLabel("Select Grade:");
        selectLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        
        String[] gradeOptions = {"A+", "A", "A-", "B+", "B", "B-", "C+", "C", "D", "F", "-"};
        JComboBox<String> gradeCombo = new JComboBox<>(gradeOptions);
        gradeCombo.setFont(new Font("Segoe UI", Font.BOLD, 16));
        gradeCombo.setPreferredSize(new Dimension(100, 45));
        gradeCombo.setBackground(Color.WHITE);
        
        JButton updateBtn = new JButton("Update Grade");
        updateBtn.setBackground(new Color(0, 140, 158));
        updateBtn.setForeground(Color.WHITE);
        updateBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        updateBtn.setPreferredSize(new Dimension(180, 45));
        updateBtn.setFocusPainted(false);
        
        updateBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Please select a student from the table first.", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            String sName = table.getValueAt(row, 0).toString();
            String cName = table.getValueAt(row, 1).toString();
            String selectedGrade = gradeCombo.getSelectedItem().toString();
            
            if (DatabaseHelper.updateStudentGrade(sName, cName, selectedGrade)) {
                JOptionPane.showMessageDialog(this, "Grade updated successfully for " + sName + "!", "Success", JOptionPane.INFORMATION_MESSAGE);
                table.setModel(DatabaseHelper.getDoctorStudents(doctorName)); 
            } else {
                JOptionPane.showMessageDialog(this, "Failed to update grade.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        bottomPanel.add(selectLabel);
        bottomPanel.add(gradeCombo);
        bottomPanel.add(updateBtn);
        
        panel.add(bottomPanel, BorderLayout.SOUTH);

        return panel;
    }

    class LightRobotEyePanel extends JPanel {
        int pulse = 0; boolean growing = true;
        public LightRobotEyePanel() {
            setOpaque(false);
            Timer t = new Timer(50, e -> {
                if(growing) pulse += 2; else pulse -= 2;
                if(pulse >= 20) growing = false;
                if(pulse <= 0) growing = true;
                repaint();
            });
            t.start();
        }
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int cx = getWidth()/2; int cy = getHeight()/2;
            g2d.setColor(new Color(226, 232, 240));
            g2d.fillOval(cx - 50, cy - 50, 100, 100);
            g2d.setColor(new Color(0, 140, 158, 40));
            g2d.fillOval(cx - 30 - pulse, cy - 30 - pulse, 60 + (pulse*2), 60 + (pulse*2));
            g2d.setColor(new Color(0, 140, 158));
            g2d.fillOval(cx - 25, cy - 25, 50, 50);
            g2d.setColor(Color.WHITE);
            g2d.fillOval(cx - 10, cy - 15, 10, 10);
        }
    }

    private void callOllama(String prompt, JTextArea chat) {
        new Thread(() -> {
            try {
                java.net.URL url = new java.net.URL("http://localhost:11434/api/generate");
                java.net.HttpURLConnection conn = (java.net.HttpURLConnection) url.openConnection();
                conn.setRequestMethod("POST");
                conn.setRequestProperty("Content-Type", "application/json; utf-8");
                conn.setDoOutput(true);
                
                String safePrompt = prompt.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", " ");
                String jsonInput = "{\"model\": \"llama3.1:8b\", \"prompt\": \"" + safePrompt + "\", \"stream\": false}";
                
                try (java.io.OutputStream os = conn.getOutputStream()) {
                    byte[] input = jsonInput.getBytes("utf-8");
                    os.write(input, 0, input.length);
                }
                
                java.util.Scanner s = new java.util.Scanner(conn.getInputStream(), "utf-8").useDelimiter("\\A");
                String res = s.hasNext() ? s.next() : "";
                
                String target = "\"response\":\"";
                int start = res.indexOf(target);
                if (start != -1) {
                    start += target.length();
                    int end = res.lastIndexOf("\",\"done\"");
                    if (end > start) {
                        String reply = res.substring(start, end)
                            .replace("\\n", "\n")
                            .replace("\\\"", "\"")
                            .replace("\\t", "\t")
                            .replace("\\\\", "\\");
                        SwingUtilities.invokeLater(() -> chat.append("[AI Assistant]: " + reply + "\n\n"));
                    }
                }
            } catch (Exception ex) {
                SwingUtilities.invokeLater(() -> chat.append("[AI Assistant]: Connection Failed. Is Ollama running on your machine?\n\n"));
            }
        }).start();
    }

    private JPanel createChatbotPanel() {
        JPanel panel = new JPanel(new BorderLayout(20, 20));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);
        LightRobotEyePanel robotEye = new LightRobotEyePanel();
        robotEye.setPreferredSize(new Dimension(150, 120));
        topPanel.add(robotEye, BorderLayout.WEST);

        JLabel botTitle = new JLabel("<html><h1 style='color:#121826; font-size:24px;'>Edusphere AI Assistant</h1><p style='color:#475569; font-size:16px;'>Context-Aware Intelligence (llama3.1:8b)</p></html>");
        topPanel.add(botTitle, BorderLayout.CENTER);
        panel.add(topPanel, BorderLayout.NORTH);

        JTextArea chat = new JTextArea("[AI Assistant]: Hello Professor " + doctorName + "! I am analyzing your students' data. How can I help you today?\n\n");
        chat.setFont(new Font("Segoe UI", Font.BOLD, 16));
        chat.setBackground(Color.WHITE);
        chat.setForeground(new Color(18, 24, 38));
        chat.setEditable(false);
        chat.setLineWrap(true);
        chat.setWrapStyleWord(true);
        chat.setMargin(new Insets(20, 20, 20, 20));
        
        JScrollPane chatScroll = new JScrollPane(chat);
        chatScroll.setBorder(BorderFactory.createLineBorder(new Color(203, 213, 225), 2));
        panel.add(chatScroll, BorderLayout.CENTER);

        JPanel inputPanel = new JPanel(new BorderLayout(10, 0));
        inputPanel.setOpaque(false);
        JTextField input = new JTextField();
        input.setPreferredSize(new Dimension(0, 55));
        input.setFont(new Font("Segoe UI", Font.BOLD, 16));
        input.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(203, 213, 225), 2), BorderFactory.createEmptyBorder(5, 15, 5, 15)));

        JButton send = new JButton("Send Message");
        send.setBackground(new Color(0, 140, 158));
        send.setForeground(Color.WHITE);
        send.setFont(new Font("Segoe UI", Font.BOLD, 16));
        
        send.addActionListener(e -> {
            String msg = input.getText().trim();
            if(!msg.isEmpty()) {
                chat.append("[You]: " + msg + "\n\n");
                
                DefaultTableModel model = DatabaseHelper.getDoctorStudents(doctorName);
                
                java.util.Map<String, java.util.List<String>> studentData = new java.util.LinkedHashMap<>();
                int totalEnrollments = model.getRowCount();
                
                for (int i = 0; i < totalEnrollments; i++) {
                    String sName = model.getValueAt(i, 0).toString();
                    String cName = model.getValueAt(i, 1).toString();
                    String grade = model.getValueAt(i, 3).toString();
                    
                    studentData.putIfAbsent(sName, new java.util.ArrayList<>());
                    studentData.get(sName).add("'" + cName + "' (Grade: " + grade + ")");
                }
                
                int distinctStudents = studentData.size();
                
                StringBuilder context = new StringBuilder();
                context.append("System: You are an expert AI assistant for Professor ").append(doctorName).append(". ");
                
                context.append("CRITICAL RULES:\n");
                context.append("1. CONCISENESS: Be extremely brief. Provide ONLY the final answer.\n");
                context.append("2. NO SQL: NEVER write SQL queries UNLESS explicitly requested.\n");
                context.append("3. ENGLISH ONLY: ALWAYS reply in English.\n");
                context.append("4. GRADE RANKING: A+ is Rank 1 (Absolute Highest). A is Rank 2. A- is Rank 3. B+ is Rank 4. B is Rank 5. B- is Rank 6. C+ is Rank 7. C is Rank 8. D is Rank 9. F is Rank 10. When finding the greatest/highest grade, Rank 1 (A+) ALWAYS beats Rank 2 (A). Ignore '-'.\n");
                context.append("5. MEMORY: Use 'Chat History' to maintain context.\n");
                
                context.append("\n--- Current Data ---\n");
                if (totalEnrollments == 0) {
                    context.append("No students enrolled.\n");
                } else {
                    context.append("Total Distinct Students: ").append(distinctStudents).append("\n");
                    context.append("Total Enrollments: ").append(totalEnrollments).append("\n\n");
                    
                    int counter = 1;
                    for (java.util.Map.Entry<String, java.util.List<String>> entry : studentData.entrySet()) {
                        context.append(counter++).append(". Student: '").append(entry.getKey())
                               .append("' | Courses: ").append(String.join(", ", entry.getValue())).append("\n");
                    }
                }
                context.append("--------------------\n");
                
                context.append("\n--- Chat History ---\n");
                String history = chat.getText();
                if (history.length() > 2500) {
                    history = history.substring(history.length() - 2500);
                }
                context.append(history);
                
                context.append("\nProfessor asks: ").append(msg);
                
                input.setText("");
                callOllama(context.toString(), chat);
            }
        });

        input.addActionListener(e -> send.doClick());
        inputPanel.add(input, BorderLayout.CENTER);
        inputPanel.add(send, BorderLayout.EAST);
        panel.add(inputPanel, BorderLayout.SOUTH);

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