 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.weeksched;

import java.sql.*;
import java.util.Properties;
import java.io.InputStream;

public class DBConnection {
    
    private static Connection conn = null;
    
    public static Connection getConnection() {
        
        try{
            
            if(conn == null || conn.isClosed()){
                try (InputStream input = DBConnection.class.getClassLoader().getResourceAsStream("db.properties")) {
                    Properties props = new Properties();
                    props.load(input);

                    String url = props.getProperty("db.url");
                    String user = props.getProperty("db.username");
                    String pass = props.getProperty("db.password");

                    conn = DriverManager.getConnection(url, user, pass);
                    System.out.println("Database connected.");
                 }
            }
        }
        catch (Exception e) {
            e.printStackTrace();
         }
         return conn;
   }
    
     public static void closeConnection(){
            try{
                if(conn != null && !conn.isClosed()) {
                    conn.close();
                    System.out.println("Database connection closed.");
                }
            }
            catch (SQLException e){
                e.printStackTrace();
            }
      }
}
