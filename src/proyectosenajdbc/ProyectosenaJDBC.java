/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectosenajdbc;

/**
 *
 * @author Usuario
 */
import java.sql.*;
public class ProyectosenaJDBC {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String usuario = "root";
        String password = "";
        String url = "jdbc:mysql://localhost:3306/proyecto_sena";
        Connection conexion;
        Statement statement;
        ResultSet rs;
        
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            System.getLogger(ProyectosenaJDBC.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
       
        
        try {
            conexion = DriverManager.getConnection(url, usuario, password);
            statement = conexion.createStatement();
            statement.executeUpdate("INSERT INTO USUARIO (id_usuario, nombre_usuario, contrasena, tipo_usuario) VALUES(23, 'Test23', '1235', 'estudiante')");
            
            rs = statement.executeQuery("SELECT * FROM USUARIO");
            rs.next();
            do {
                System.out.println(rs.getInt("id_usuario") + ": " + rs.getString("nombre_usuario")); 
            } while (rs.next());
            
        } catch (SQLException ex) {
            System.getLogger(ProyectosenaJDBC.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        
    }
    
}
