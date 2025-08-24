/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.weeksched;

import com.weeksched.Pages.Login;
import com.weeksched.Pages.SchedulePage;

public class MainApp {
    public static void main(String[] args) {
        
         Login LoginFrame = new Login();
         LoginFrame.setVisible(true);
         LoginFrame.pack();
         LoginFrame.setLocationRelativeTo(null);

//        User user = new User(123, "Shane", "Instructor", "email", null);
//        SchedulePage schedulePage = new SchedulePage(user);
//        schedulePage.setVisible(true);
//        schedulePage.pack();
//        schedulePage.setLocationRelativeTo(null);

    }
}
