/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.weeksched;

import com.weeksched.Pages.Login;

public class MainApp {
    public static void main(String[] args) {
        
         Login LoginFrame = new Login();
         LoginFrame.setVisible(true);
         LoginFrame.pack();
         LoginFrame.setLocationRelativeTo(null);


//        // Student views schedule
//        Student.viewSchedule(1);
//
//        // Instructor cancels class #1
//        Instructor.updateScheduleStatus(1, "Cancelled");
    }
}
