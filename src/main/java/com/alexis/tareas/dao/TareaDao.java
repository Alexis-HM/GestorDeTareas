package com.alexis.tareas.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.alexis.tareas.model.Tarea;

public class TareaDao {
    
    public void insertarTarea(Tarea tarea) {

        String sql = "INSERT INTO tareas (titulo, descripcion, fecha_limite, estado) VALUES (?, ?, ?, ?)";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, tarea.getTitulo());
            ps.setString(2, tarea.getDescripcion());
            ps.setDate(3, new java.sql.Date(tarea.getFechaLimite().getTime()));
            ps.setString(4, tarea.getEstado());
            ps.executeUpdate();
            System.out.println("Tarea insertada correctamente.");

        } catch (SQLException e) {
            System.err.println("Error al insertar la tarea: " + e.getMessage());
        }

        
    }
       // READ
    public List<Tarea> findAll() {
        List<Tarea> lista = new ArrayList<>();
        String sql = "SELECT * FROM tareas";

        try (Connection con = ConexionBD.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Tarea tarea = new Tarea();
                tarea.setId(rs.getInt("id"));
                tarea.setTitulo(rs.getString("titulo"));
                tarea.setDescripcion(rs.getString("descripcion"));
                tarea.setFechaLimite(rs.getDate("fecha_limite"));
                tarea.setEstado(rs.getString("estado"));

                lista.add(tarea);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    // UPDATE
    public void update(Tarea tarea) {
        String sql = "UPDATE tareas SET titulo=?, descripcion=?, fecha_limite=?, estado=? WHERE id=?";
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, tarea.getTitulo());
            ps.setString(2, tarea.getDescripcion());
            ps.setDate(3, new java.sql.Date(tarea.getFechaLimite().getTime()));
            ps.setString(4, tarea.getEstado());
            ps.setInt(5, tarea.getId());

            ps.executeUpdate();
            System.out.println("✅ Tarea actualizada correctamente");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public void delete(int id) {
        String sql = "DELETE FROM tareas WHERE id=?";
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("✅ Tarea eliminada correctamente");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Find by ID
    public Tarea findById(int id) {
        String sql = "SELECT * FROM tareas WHERE id=?";
        Tarea tarea = null;

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    tarea = new Tarea();
                    tarea.setId(rs.getInt("id"));
                    tarea.setTitulo(rs.getString("titulo"));
                    tarea.setDescripcion(rs.getString("descripcion"));
                    tarea.setFechaLimite(rs.getDate("fecha_limite"));
                    tarea.setEstado(rs.getString("estado"));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return tarea;
    }   
}
