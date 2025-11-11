package org.example.fin;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.*;
import java.util.ArrayList;

public class Pokedex {
    Connection conexion;

    public Pokedex(){
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conexion = DriverManager.getConnection("jdbc:mysql://localhost:3306/fin", "root", "2004Jjaa");
        } catch (Exception cnfe) {
            cnfe.printStackTrace();
        }
    }

    public void insertar(Pokemon pokemon) {
        String sentenciaSql = "INSERT INTO pokemons (nombre, tipo, hp, attack, defense) VALUES (?, ?, ?, ?, ?)";
        PreparedStatement sentencia = null;
        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setString(1, pokemon.getNombre());
            sentencia.setString(2, pokemon.getTipo());
            sentencia.setInt(3, pokemon.getHp());
            sentencia.setInt(4, pokemon.getAttack());
            sentencia.setInt(5, pokemon.getDefense());
            sentencia.executeUpdate();
        } catch (Exception sqle) {
            sqle.printStackTrace();
        }
    }

    public void modificar(Pokemon pokemon) {
        String sentenciaSql = "UPDATE pokemons SET nombre = ?, tipo = ?, hp = ?, attack = ?, defense = ? WHERE id = ?";
        PreparedStatement sentencia = null;
        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setString(1, pokemon.getNombre());
            sentencia.setString(2, pokemon.getTipo());
            sentencia.setInt(3, pokemon.getHp());
            sentencia.setInt(4, pokemon.getAttack());
            sentencia.setInt(5, pokemon.getDefense());
            sentencia.setInt(6, pokemon.getId());
            sentencia.executeUpdate();
        } catch (SQLException sqle) {
            sqle.printStackTrace();
        }
    }

    public void eliminar(int id) {
        String sentenciaSql = "DELETE FROM pokemons WHERE id = ?";
        PreparedStatement sentencia = null;
        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setInt(1, id);
            sentencia.executeUpdate();
        } catch (SQLException sqle) {
            sqle.printStackTrace();
        }
    }


    public ArrayList<Pokemon> consultar() {
        String sentenciaSql = "SELECT * FROM pokemons";
        PreparedStatement sentencia = null;
        ResultSet rs = null;
        ArrayList<Pokemon> pokemons = new ArrayList<>();
        try{
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.executeQuery();
            rs = sentencia.getResultSet();
            while (rs.next()) {
                Pokemon p=new Pokemon();
                p.setId(rs.getInt("id"));
                p.setNombre(rs.getString("nombre"));
                p.setTipo(rs.getString("tipo"));
                p.setHp(rs.getInt("hp"));
                p.setAttack(rs.getInt("attack"));
                p.setDefense(rs.getInt("defense"));
                pokemons.add(p);
            }
        }catch (SQLException sqle){
            sqle.printStackTrace();
        }
        return pokemons;
    }

    public ObservableList<Pokemon> consultarFx() {
        String sentenciaSql = "SELECT * FROM pokemons";
        PreparedStatement sentencia = null;
        ResultSet rs = null;
        ObservableList pokemons = FXCollections.observableArrayList();
        try{
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.executeQuery();
            rs = sentencia.getResultSet();
            while (rs.next()) {
                Pokemon p=new Pokemon();
                p.setId(rs.getInt("id"));
                p.setNombre(rs.getString("nombre"));
                p.setTipo(rs.getString("tipo"));
                p.setHp(rs.getInt("hp"));
                p.setAttack(rs.getInt("attack"));
                p.setDefense(rs.getInt("defense"));
                pokemons.add(p);
            }
        }catch (SQLException sqle){
            sqle.printStackTrace();
        }
        return pokemons;
    }

}
