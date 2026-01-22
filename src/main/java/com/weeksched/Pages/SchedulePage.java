/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.weeksched.Pages;

import com.weeksched.DBConnection;
import com.weeksched.EmailService;
import com.weeksched.User;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import static javax.swing.WindowConstants.EXIT_ON_CLOSE;

/**
 *
 * @author User
 */
public class SchedulePage extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(SchedulePage.class.getName());
    private User loggedInUser;
    
    private Connection conn = DBConnection.getConnection();

    
    private String[] days = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"};
    private HashMap<String, JPanel> dayColumns;
    
    public SchedulePage(User user) {
        this.loggedInUser = user;
        initComponents();
        setupUI();
        WeeklyScheduleUI();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Main = new javax.swing.JPanel();
        Header = new javax.swing.JPanel();
        Left = new javax.swing.JPanel();
        SystemTitle = new javax.swing.JLabel();
        AddSchedBtn = new javax.swing.JButton();
        Right = new javax.swing.JPanel();
        Info = new javax.swing.JPanel();
        Greetings = new javax.swing.JLabel();
        Role = new javax.swing.JLabel();
        LogoutBtn = new javax.swing.JButton();
        ScheduleView = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        Main.setBackground(new java.awt.Color(255, 255, 255));
        Main.setPreferredSize(new java.awt.Dimension(1000, 700));
        Main.setLayout(new java.awt.BorderLayout());

        Header.setBackground(new java.awt.Color(255, 255, 255));
        Header.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        Header.setPreferredSize(new java.awt.Dimension(1000, 60));
        Header.setLayout(new javax.swing.BoxLayout(Header, javax.swing.BoxLayout.LINE_AXIS));

        Left.setBackground(new java.awt.Color(0, 51, 51));
        Left.setMinimumSize(new java.awt.Dimension(390, 40));
        Left.setPreferredSize(new java.awt.Dimension(600, 51));
        Left.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        SystemTitle.setBackground(new java.awt.Color(0, 51, 51));
        SystemTitle.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        SystemTitle.setForeground(new java.awt.Color(255, 255, 255));
        SystemTitle.setText("BSIT Weekly Schedule");
        SystemTitle.setAlignmentY(0.0F);
        SystemTitle.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        Left.add(SystemTitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(28, 8, 240, 40));

        AddSchedBtn.setBackground(new java.awt.Color(0, 153, 153));
        AddSchedBtn.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        AddSchedBtn.setForeground(new java.awt.Color(255, 255, 255));
        AddSchedBtn.setText("New Schedule");
        AddSchedBtn.setAlignmentY(0.0F);
        AddSchedBtn.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        AddSchedBtn.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        AddSchedBtn.setInheritsPopupMenu(true);
        AddSchedBtn.setMargin(new java.awt.Insets(0, 0, 0, 0));
        AddSchedBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AddSchedBtnActionPerformed(evt);
            }
        });
        Left.add(AddSchedBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(278, 14, 110, 30));

        Header.add(Left);

        Right.setBackground(new java.awt.Color(0, 51, 51));
        Right.setAlignmentX(0.0F);
        Right.setAlignmentY(0.0F);
        Right.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        Right.setMaximumSize(new java.awt.Dimension(50, 60));
        Right.setMinimumSize(new java.awt.Dimension(50, 60));
        Right.setPreferredSize(new java.awt.Dimension(300, 60));
        Right.setLayout(new java.awt.GridBagLayout());

        Info.setBackground(new java.awt.Color(0, 51, 51));
        Info.setForeground(new java.awt.Color(255, 255, 255));
        Info.setMaximumSize(new java.awt.Dimension(500, 500));
        Info.setPreferredSize(new java.awt.Dimension(180, 53));

        Greetings.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Greetings.setForeground(new java.awt.Color(255, 255, 255));
        Greetings.setText("Welcome, Shane!");
        Greetings.setAlignmentY(0.0F);
        Greetings.setPreferredSize(new java.awt.Dimension(128, 20));

        Role.setForeground(new java.awt.Color(255, 255, 255));
        Role.setText("Student");
        Role.setAlignmentY(0.0F);
        Role.setMaximumSize(new java.awt.Dimension(30, 5));
        Role.setMinimumSize(new java.awt.Dimension(30, 5));

        javax.swing.GroupLayout InfoLayout = new javax.swing.GroupLayout(Info);
        Info.setLayout(InfoLayout);
        InfoLayout.setHorizontalGroup(
            InfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(InfoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(InfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Greetings, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Role, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        InfoLayout.setVerticalGroup(
            InfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(InfoLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(Greetings, javax.swing.GroupLayout.PREFERRED_SIZE, 14, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Role, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        Right.add(Info, new java.awt.GridBagConstraints());

        LogoutBtn.setBackground(new java.awt.Color(0, 153, 153));
        LogoutBtn.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        LogoutBtn.setForeground(new java.awt.Color(255, 255, 255));
        LogoutBtn.setText("Logout");
        LogoutBtn.setAlignmentX(0.5F);
        LogoutBtn.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        LogoutBtn.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        LogoutBtn.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        LogoutBtn.setMaximumSize(new java.awt.Dimension(70, 30));
        LogoutBtn.setMinimumSize(new java.awt.Dimension(70, 30));
        LogoutBtn.setPreferredSize(new java.awt.Dimension(84, 30));
        LogoutBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LogoutBtnActionPerformed(evt);
            }
        });
        Right.add(LogoutBtn, new java.awt.GridBagConstraints());

        Header.add(Right);

        Main.add(Header, java.awt.BorderLayout.PAGE_START);

        ScheduleView.setBackground(new java.awt.Color(255, 255, 255));
        ScheduleView.setLayout(new java.awt.BorderLayout());
        Main.add(ScheduleView, java.awt.BorderLayout.CENTER);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Main, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Main, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void LogoutBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LogoutBtnActionPerformed
        Login loginPage = new Login();
        loginPage.setVisible(true);
        loginPage.pack();
        loginPage.setLocationRelativeTo(null);
        this.dispose();
    }//GEN-LAST:event_LogoutBtnActionPerformed

    private void AddSchedBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AddSchedBtnActionPerformed
        // TODO add your handling code here
    }//GEN-LAST:event_AddSchedBtnActionPerformed

    // ===== ADD NEW SCHEDULE ===== 
    public void addSchedule(String name, String day, String start_time, String end_time, int instructor_id, String section, String status, String room){
         try{
            String sql;
            sql = "INSERT INTO schedule (name, day, start_time, end_time,  instructor_id, section, status, room ) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            
            stmt.setString(1, name);
            stmt.setString(2, day);
            stmt.setString(3, start_time);
            stmt.setString(4, end_time);
            stmt.setInt(5, instructor_id);
            stmt.setString(6, section);
            stmt.setString(7, status);
            stmt.setString(8, room);
        }
         
        catch (SQLException e){
            JOptionPane.showMessageDialog(this, "SQL Error: " + e.getMessage());
        }
    }
    
    private void setupUI(){
        Greetings.setText("Welcome, " + loggedInUser.getName() + "!");
        Role.setText(loggedInUser.getRole());
        
        if (userRole("Student")) {
               AddSchedBtn.setVisible(false);
        }
        else if (userRole("Instructor")){

        }
    }
    
    
    // ===== SCHEDULE VIEW ===== 
    private void WeeklyScheduleUI(){
        
        ScheduleView.removeAll();
        
        JPanel mainPanel = new JPanel(new GridLayout(1, days.length, 10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        dayColumns = new HashMap<>();
        
        for(String day : days){
            JPanel dayPanel = new JPanel();
            dayPanel.setLayout(new BoxLayout(dayPanel, BoxLayout.Y_AXIS));
            dayPanel.setBorder(BorderFactory.createTitledBorder(day));
            dayColumns.put(day, dayPanel);
            mainPanel.add(dayPanel);
        }
        
        ScheduleView.setLayout(new BorderLayout());
        ScheduleView.add(mainPanel, BorderLayout.CENTER);
        
        
        // ===== FETCHING SCHEDULES FROM DATABASE ===== 
        try{
            String sql;
            
            if (userRole("Instructor")){
                sql = " SELECT schedule.*, users.name AS instructor_name FROM schedule JOIN users ON schedule.instructor_id = users.user_no WHERE instructor_id=? ORDER BY start_time ASC";
            }
            else if (userRole("Student")){
                sql = " SELECT schedule.*, users.name AS instructor_name FROM schedule JOIN users ON schedule.instructor_id = users.user_no WHERE schedule.section=? ORDER BY start_time ASC";       
            } else {
                sql = "SELECT * FROM schedule";
            }
            
            PreparedStatement stmt = conn.prepareStatement(sql);
            
            if (userRole("Instructor")){
                  stmt.setInt(1, loggedInUser.getUserId());
            } else if (userRole("Student")) {
                 stmt.setString(1, loggedInUser.getSection());
            }
            
            try(ResultSet rs = stmt.executeQuery()){
                
                while (rs.next()){
                    int id = rs.getInt("id");
                    String schedName = rs.getString("name");
                    String schedDay = rs.getString("day");
                    String schedStartTime = rs.getString("start_time");
                    String schedEndTime = rs.getString("end_time");
                    String schedInstructor = rs.getString("instructor_name");
                    String schedSection = rs.getString("section");
                    String schedRoom = rs.getString("room");
                    String schedStatus = rs.getString("status");

                    addSchedule(id, schedDay, schedName, schedStartTime, schedInstructor, schedSection, schedRoom, schedStatus);
                    
                }
                
            } catch (SQLException e){
                  JOptionPane.showMessageDialog(this, "SQL Error: " + e.getMessage());
            }
            
        } catch (Exception e){
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage());
        }
        
        
        ScheduleView.revalidate();
        ScheduleView.repaint();
    }
    
    // ===== EACH SCHEDULE =====
    private JPanel createScheduleBox(int id, String name, String time, String instructor, String section, String room, String status){
        JPanel box = new JPanel();
        box.setLayout(new BoxLayout(box, BoxLayout.Y_AXIS));
        box.setBackground(new Color(135, 206, 250));

       if(status.equalsIgnoreCase("cancelled")){
            box.setBackground(new Color(0, 0, 0));
       }
        
        box.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
        box.setMaximumSize(new Dimension(150, 80));
        
        JLabel nameL = new JLabel(name, SwingConstants.CENTER);
        JLabel timeL = new JLabel(time, SwingConstants.CENTER);
        JLabel instructorL = new JLabel(instructor, SwingConstants.CENTER);
        JLabel sectionL = new JLabel(section, SwingConstants.CENTER);
        JLabel roomL = new JLabel(room, SwingConstants.CENTER);
        
        nameL.setAlignmentX(Component.CENTER_ALIGNMENT);
        timeL.setAlignmentX(Component.CENTER_ALIGNMENT);
        instructorL.setAlignmentX(Component.CENTER_ALIGNMENT);
        sectionL.setAlignmentX(Component.CENTER_ALIGNMENT);
        roomL.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        box.add(nameL);
        box.add(timeL);
        box.add(instructorL);
        box.add(sectionL);
        box.add(roomL);
        
        
        // ===== TINY WINDOWS ===== 
        
        if(userRole("Instructor")){
            box.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e){
                    String[] options;
                    
                    if(status.equalsIgnoreCase("Active")){
                        options = new String[]{"No Class", "Reschedule", "Edit & Delete"};
                    } else {
                        options =  new String[]{"Has Class", "Reschedule", "Edit & Delete"};                        
                    }
                    
                    int choice = JOptionPane.showOptionDialog(box,
                           name + "\n" + time + "\n"  + room + "\n"  + section + "\n" + instructor + "\n\n",
                            "Schedule Options",
                            JOptionPane.DEFAULT_OPTION,
                            JOptionPane.INFORMATION_MESSAGE,
                            null, options, EXIT_ON_CLOSE );

                    switch(choice){
                        case 0:
                            if (status.equalsIgnoreCase("Active")){
                                
                                updateSchedStatus(id, "Cancelled");
                                EmailService.sendUpdatesToStudents(name, section, "Cancelled");
                            }
                            else { 
                                updateSchedStatus(id, "Active");
                                EmailService.sendUpdatesToStudents(name, section, "Active");
                            }
                            
                            WeeklyScheduleUI();
                            break;
                            
                        case 1: JOptionPane.showMessageDialog(box, "Rescheduled"); break;
                        
                        case 2: JOptionPane.showMessageDialog(box, "Edit & Delete"); break;
                        
                        default: break;
                    }
                }
            });
        }
        
        return box;

    }
    
    
    // ===== ADD NEW SCHEDULE =====
    
    private void addSchedule(int id, String day, String name, String time, String instructor, String section, String room, String status){
        JPanel scheduleBox = createScheduleBox(id, name, time, instructor, section, room, status);
        
        if (dayColumns.containsKey(day)){
            dayColumns.get(day).add(scheduleBox);
            dayColumns.get(day).revalidate();
            dayColumns.get(day).repaint();
        }
    }
    
    
    
    
    // ===== ACTIONS =====
    
    private void updateSchedStatus(int scheduleID, String newStatus){
        try{
            String sql = "UPDATE  schedule SET status=? WHERE id=?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, newStatus);
            stmt.setInt(2, scheduleID);
            stmt.executeUpdate();
            stmt.close();
            JOptionPane.showMessageDialog(null, "Schedule updated to " + newStatus);
            
        }
        catch (Exception e){
            JOptionPane.showMessageDialog(null, "Error updating schedule. " + e.getMessage());
        }
        
    }
    
    

    
    // ===== OTHERS =====
    private boolean userRole(String role){
        return loggedInUser.getRole().equalsIgnoreCase(role);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton AddSchedBtn;
    private javax.swing.JLabel Greetings;
    private javax.swing.JPanel Header;
    private javax.swing.JPanel Info;
    private javax.swing.JPanel Left;
    private javax.swing.JButton LogoutBtn;
    private javax.swing.JPanel Main;
    private javax.swing.JPanel Right;
    private javax.swing.JLabel Role;
    private javax.swing.JPanel ScheduleView;
    private javax.swing.JLabel SystemTitle;
    // End of variables declaration//GEN-END:variables
}
