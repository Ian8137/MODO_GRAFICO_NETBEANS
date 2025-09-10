/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package grafico_db;

import java.sql.*;

public class Operaciones_tabla {

    private Connection conn;

    public Operaciones_tabla() {
        conn = BasePersona.getConnection();
    }

    public boolean insertarPersona(int id, String nombre, String apellido, int edad) {
        String sqlInsert = "INSERT INTO datos_persona VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sqlInsert)) {
            ps.setInt(1, id);
            ps.setString(2, nombre);
            ps.setString(3, apellido);
            ps.setInt(4, edad);
            ps.executeUpdate();
            return true;
        } catch (SQLException ex) {
            System.out.println("Error al insertar: "+ex.getMessage());
            return false;
        }
    }

    public ResultSet obtenerPersonas() {
        String sqlSelect = "SELECT * FROM datos_persona";
        try {
            Statement stmt = conn.createStatement();
            return stmt.executeQuery(sqlSelect);
        } catch (SQLException ex) {
            System.out.println("Error al obtener personas: "+ex.getMessage());
            return null;
        }
    }
}
