package koneksi;

import java.sql.*;
import javax.swing.JOptionPane;

/**
 *
 * @author OMIE
 */
public class Koneksi {
    Connection con;
        public static Connection BukaKoneksi(){
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/apotek?zeroDateTimeBehavior=CONVERT_TO_NULL", "root", "");
            return con;
            } catch (Exception e){
                JOptionPane.showMessageDialog(null, e);
                return null;
            }   
      }
}