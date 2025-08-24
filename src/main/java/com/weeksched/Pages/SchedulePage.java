/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.weeksched.Pages;

import com.weeksched.DBConnection;
import com.weeksched.EmailService;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

import com.weeksched.User;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;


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
        Greetings = new javax.swing.JLabel();
        LogoutBtn = new javax.swing.JButton();
        Role = new javax.swing.JLabel();
        SystemTitle = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        ScheduleView = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setPreferredSize(new java.awt.Dimension(1000, 555));

        Main.setPreferredSize(new java.awt.Dimension(1000, 555));
        Main.setLayout(null);

        Header.setBackground(new java.awt.Color(153, 255, 204));
        Header.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        Header.setPreferredSize(new java.awt.Dimension(1000, 555));

        Greetings.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Greetings.setForeground(new java.awt.Color(51, 51, 51));
        Greetings.setText("Welcome, Shane!");

        LogoutBtn.setBackground(new java.awt.Color(0, 255, 204));
        LogoutBtn.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        LogoutBtn.setForeground(new java.awt.Color(51, 51, 51));
        LogoutBtn.setText("Logout");
        LogoutBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LogoutBtnActionPerformed(evt);
            }
        });

        Role.setForeground(new java.awt.Color(51, 51, 51));
        Role.setText("Student");
        Role.setMaximumSize(new java.awt.Dimension(30, 5));
        Role.setMinimumSize(new java.awt.Dimension(30, 5));

        SystemTitle.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        SystemTitle.setForeground(new java.awt.Color(51, 51, 51));
        SystemTitle.setText("BSIT Weekly Schedule");

        jButton1.setBackground(new java.awt.Color(0, 255, 204));
        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton1.setForeground(new java.awt.Color(51, 51, 51));
        jButton1.setText("New Schedule");
        jButton1.setMargin(new java.awt.Insets(0, 0, 0, 0));

        javax.swing.GroupLayout HeaderLayout = new javax.swing.GroupLayout(Header);
        Header.setLayout(HeaderLayout);
        HeaderLayout.setHorizontalGroup(
            HeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, HeaderLayout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(SystemTitle)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 349, Short.MAX_VALUE)
                .addGroup(HeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Role, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Greetings, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(LogoutBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32))
        );
        HeaderLayout.setVerticalGroup(
            HeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(HeaderLayout.createSequentialGroup()
                .addGap(8, 8, 8)
                .addGroup(HeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(SystemTitle)
                    .addComponent(Role, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(HeaderLayout.createSequentialGroup()
                        .addGroup(HeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(Greetings, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(LogoutBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(3, 3, 3)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        Main.add(Header);
        Header.setBounds(0, 0, 1000, 50);

        ScheduleView.setBackground(new java.awt.Color(255, 255, 255));
        ScheduleView.setPreferredSize(new java.awt.Dimension(1000, 555));

        javax.swing.GroupLayout ScheduleViewLayout = new javax.swing.GroupLayout(ScheduleView);
        ScheduleView.setLayout(ScheduleViewLayout);
        ScheduleViewLayout.setHorizontalGroup(
            ScheduleViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        ScheduleViewLayout.setVerticalGroup(
            ScheduleViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 590, Short.MAX_VALUE)
        );

        Main.add(ScheduleView);
        ScheduleView.setBounds(0, 50, 1000, 590);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Main, javax.swing.GroupLayout.PREFERRED_SIZE, 985, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(Main, javax.swing.GroupLayout.PREFERRED_SIZE, 516, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(39, Short.MAX_VALUE))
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

    private void setupUI(){
        Greetings.setText("Welcome, " + loggedInUser.getName() + "!");
        Role.setText(loggedInUser.getRole());
        
        if (userRole("Student")) {
               jButton1.setVisible(false);
        }
        else if (userRole("Instructor")){

        }
    }
    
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
                                 sendEmail(name, section, "Cancelled");
                            }
                            else { 
                                updateSchedStatus(id, "Active");
                                sendEmail(name, section, "Active");                                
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
    
    private void sendEmail(String scheduleName, String section, String status ){
        
        SwingWorker<Void, Void> worker = new SwingWorker<>() {
            @Override
            protected Void doInBackground(){
                 try{
                        String sql = "SELECT email FROM users WHERE section=?";
                        PreparedStatement stmt = conn.prepareStatement(sql);
                        stmt.setString(1, section);
                        ResultSet rs = stmt.executeQuery();

                        if(rs.next()){
                            String studentEmail = rs.getString("email");

                            String msg = status.equalsIgnoreCase("Cancelled") ? "Yehey! No class for " : "You have class for ";
                            String msgStatus = status.equalsIgnoreCase("Cancelled")? "NO CLASS" : "HAS CLASS";

                            EmailService.sendEmail(studentEmail, scheduleName + ": " + msgStatus,  msg + scheduleName);

                        }

                        System.out.println("Students are notified");

                    } catch (Exception e){
                        JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
                    }
                    
                 return null;

            }
        };
         
        worker.execute();
 
    }

    
    // ===== OTHERS =====
    private boolean userRole(String role){
        return loggedInUser.getRole().equalsIgnoreCase(role);
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Greetings;
    private javax.swing.JPanel Header;
    private javax.swing.JButton LogoutBtn;
    private javax.swing.JPanel Main;
    private javax.swing.JLabel Role;
    private javax.swing.JPanel ScheduleView;
    private javax.swing.JLabel SystemTitle;
    private javax.swing.JButton jButton1;
    // End of variables declaration//GEN-END:variables
}
