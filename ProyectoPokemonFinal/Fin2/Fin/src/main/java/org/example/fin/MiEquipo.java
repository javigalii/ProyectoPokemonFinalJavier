package org.example.fin;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.*;

public class MiEquipo {

    private static final String DB_URL = "jdbc:mysql://localhost:3306/fin";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "2004Jjaa";


    public ObservableList<Pokemon> consultarFx() {
        ObservableList<Pokemon> lista = FXCollections.observableArrayList();
        String sql = "SELECT id, nombre, tipo, hp, attack, defense FROM pokemonsequipo";

        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Pokemon p = new Pokemon();
                p.setId(rs.getInt("id"));
                p.setNombre(rs.getString("nombre"));
                p.setTipo(rs.getString("tipo"));
                p.setHp(rs.getInt("hp"));
                p.setAttack(rs.getInt("attack"));
                p.setDefense(rs.getInt("defense"));
                lista.add(p);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }


    public void eliminar(int id) {
        String sql = "DELETE FROM pokemonsEquipo WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
