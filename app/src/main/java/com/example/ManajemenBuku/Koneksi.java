
package com.example.ManajemenBuku;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class Koneksi {
    private static Connection conn;
    
    public static Connection getConnection(){
        try{
                String url = "jdbc:mysql://localhost:3306/perpustakaan";
                String user = "root";
                String password = "";
                
                Class.forName("com.mysql.cj.jdbc.Driver");
                conn = DriverManager.getConnection(url, user, password);
                return conn;
            } catch(ClassNotFoundException | SQLException e){
                JOptionPane.showMessageDialog(null, "Koneksi Gagal : " + e.getMessage());
                return null;
            }
    
            }
}
