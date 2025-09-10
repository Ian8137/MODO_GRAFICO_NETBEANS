/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package grafico_db;

import javax.swing.table.DefaultTableModel;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Manejar_Datos {

    Operaciones_tabla personaDAO = new Operaciones_tabla();

    public boolean agregarPersona(int id, String nombre, String apellido, int edad) {
        return personaDAO.insertarPersona(id, nombre, apellido, edad);
    }

    public DefaultTableModel cargarTablaPersonas() {
        String[] columnas = {"ID_PERSONA", "NOMBRE", "APELLIDO", "EDAD"};
        DefaultTableModel modelo = new DefaultTableModel(null, columnas);

        ResultSet rs = personaDAO.obtenerPersonas();

        try {
            while (rs != null && rs.next()) {
                Object[] fila = {
                    rs.getInt("ID_PERSONA"),
                    rs.getString("NOMBRE"),
                    rs.getString("APELLIDO"),
                    rs.getInt("EDAD")
                };
                modelo.addRow(fila);
            }
        } catch (SQLException e) {
            System.out.println("Error al llenar tabla: "+e.getMessage());
        }

        return modelo;
    }
}
