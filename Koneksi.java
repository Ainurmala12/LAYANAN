/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package koneksi;

import java.sql.*;//memanggil plugin sql
import javax.swing.*;//memanggil mysql jdbc
/**
 *
 * @author IBNU
 */
public class Koneksi {
    public static Connection KoneksiDB() {
        try {
            Class.forName("com.mysql.jdbc.Driver");// memanggil driver JDBC
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost/layanan", "root", "");
            return conn;  
        } catch (ClassNotFoundException | SQLException e) {
            JOptionPane.showMessageDialog(null, e);
        }
        return null;
    }
}

