/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package codificacionga7.pkg220501096.aa2.ev01;

/**
 *
 * @author victo
 */
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;
public class CodificacionGA7220501096AA2EV01 {

    public static void main(String[] args) {
        String usuario = "root";
        String password = "";
        String url = "jdbc:mysql://localhost:3306/keilo_technology";
        Connection conexion;
        Statement statement;
        ResultSet rs;
        
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(CodificacionGA7220501096AA2EV01.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        try {
            conexion=DriverManager.getConnection(url,usuario,password);
            statement=conexion.createStatement();
            rs =statement.executeQuery("select * from productos");
            while(rs.next()){
                System.out.println(rs.getInt("id_producto")+". "+rs.getString("nombre"));            
            }
            
            /*/Insert
            statement.executeUpdate("INSERT INTO `productos` (`id_producto`, `nombre`, `precio`, `stock`, `categoria`) VALUES (NULL, 'Pantalla', 1000, 2, 'monitores');");
            System.out.println("");
            rs = statement.executeQuery("select * from productos");
            while(rs.next()){
                System.out.println(rs.getInt("id_producto")+". "+rs.getString("nombre"));
            }*/
            
            /*/Actualizar
            statement.executeUpdate("UPDATE `productos` SET nombre = 'Pantalla 50' WHERE `productos`.`id_producto` = 10;");
            System.out.println("");
            rs = statement.executeQuery("select * from productos");
            while(rs.next()){
                System.out.println(rs.getInt("id_producto")+". "+rs.getString("nombre"));
            }*/
            
            //Eliminar
            statement.executeUpdate("DELETE FROM `productos` WHERE `id_producto` = 10;");
            System.out.println("");
            rs = statement.executeQuery("select * from productos");
            while(rs.next()){
                System.out.println(rs.getInt("id_producto")+". "+rs.getString("nombre"));
            }
            
        }catch (SQLException ex) {
            Logger.getLogger(CodificacionGA7220501096AA2EV01.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
}
