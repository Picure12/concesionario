package org.example;

import java.sql.*;
import java.util.ArrayList;

public class CocheRepositorio {

    public ArrayList<Coche> obtenerTodos() {
        ArrayList<Coche> lista = new ArrayList<>();
        String sql = "SELECT * FROM coches";

        try (Connection conn = ConexionBD.obtenerConexion();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {

                String marca = rs.getString("marca");
                int anio = rs.getInt("anio");
                String color = rs.getString("color");

                Coche coche = new Coche(marca, anio, color);
                lista.add(coche);
            }
        } catch (SQLException e) {
            System.err.println("ERROR al consultar: " + e.getMessage());
        }
        return lista;
    }


    public void insertar(Coche coche) {
        String sql = "INSERT INTO coches (marca, anio, color) VALUES (?, ?, ?)";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, coche.getMarca());
            pstmt.setInt(2, coche.getAnio());
            pstmt.setString(3, coche.getColor());

            pstmt.executeUpdate();
            System.out.println("Coche insertado correctamente.");
        } catch (SQLException e) {
            System.err.println("ERROR al insertar: " + e.getMessage());
        }
    }


    public void actualizar(int id, Coche coche) {
        String sql = "UPDATE coches SET marca = ?, anio = ?, color = ? WHERE id = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, coche.getMarca());
            pstmt.setInt(2, coche.getAnio());
            pstmt.setString(3, coche.getColor());
            pstmt.setInt(4, id);

            pstmt.executeUpdate();
            System.out.println(" Coche actualizado.");
        } catch (SQLException e) {
            System.err.println(" ERROR al actualizar: " + e.getMessage());
        }
    }

    // 4. ELIMINAR (Delete)
    public void eliminar(int id) {
        String sql = "DELETE FROM coches WHERE id = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            pstmt.executeUpdate();
            System.out.println(" Coche eliminado.");
        } catch (SQLException e) {
            System.err.println(" ERROR al eliminar: " + e.getMessage());
        }
    }
}