package com.alexis.tareas.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
    
    public static Connection getConnection() {
        String url = "jdbc:mysql://localhost:3306/gestor_tareas"; // Reemplaza con tu base de datos
        String usuario = "root"; // Reemplaza con tu usuario de MySQL
        String password = ""; // Reemplaza con tu contraseña

        try {
        
            // Establecer la conexión
            Connection con = DriverManager.getConnection(url, usuario, password);

            System.out.println("¡Conexión a la base de datos exitosa!");

            // Aquí puedes cerrar la conexión si no la necesitas más
            return con;

        } catch (SQLException e) {
            System.err.println("Error al conectar a la base de datos: " + e.getMessage());
            return null;
        }
    }
}