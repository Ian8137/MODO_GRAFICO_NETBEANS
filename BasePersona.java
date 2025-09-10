/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package grafico_db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class BasePersona {

    private static final String URL = "jdbc:mysql://localhost:3306/persona?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection getConnection() {
        try {
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Conectado");
            return conn;
        } catch (SQLException ex) {
            System.out.println("Error al conectar: "+ex.getMessage());
            return null;
        }
    }
}