package org.example.fin;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.io.IOException;
import java.io.InputStream;
import java.sql.*;
import java.util.Random;



public class CapturaController {

    @FXML private Label lblPokemon;

    @FXML private TextArea outputArea;

    @FXML private Button btnCapturar;
    @FXML private Button btnVolverCaptura;

    @FXML private ImageView imgPokemon;

    private String pokemonActual;
    private String tipo;
    private int hp;
    private int attack;
    private int defense;
    private Connection conn;


    @FXML
    public void initialize() {
        try {
            // Ajusta URL, usuario y contraseña según tu BD
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/fin", "root", "2004Jjaa");

            // Carga un Pokémon aleatorio
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT nombre, tipo, hp, attack, defense FROM pokemons ORDER BY RAND() LIMIT 1");
            if (rs.next()) {
                pokemonActual = rs.getString("nombre");
                tipo = rs.getString("tipo");
                hp = rs.getInt("hp");
                attack = rs.getInt("attack");
                defense = rs.getInt("defense");
                lblPokemon.setText(pokemonActual);
                String fileName = pokemonActual.toLowerCase() + ".png";
                InputStream imgStream =
                        getClass().getResourceAsStream("/org/example/fin/Imgpokemons/" + fileName);
                if (imgStream != null) {
                    Image img = new Image(imgStream);
                    imgPokemon.setImage(img);
                }
            }
            rs.close();
            st.close();

            btnCapturar.setOnAction(e -> capturar());
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    private void capturar() {
        String msg = "Lanzando Pokéball a " + pokemonActual + "...\n";
        outputArea.appendText(msg);
        boolean exito = new Random().nextInt(3) == 0;

        if (exito) {
            try {
                // Cuenta cuántos hay ya en el equipo
                PreparedStatement cuenta = conn.prepareStatement(
                        "SELECT COUNT(*) AS cnt FROM pokemonsequipo");
                ResultSet crs = cuenta.executeQuery();
                crs.next();
                int cnt = crs.getInt("cnt");
                crs.close();
                cuenta.close();

                if (cnt < 6) {
                    PreparedStatement ins = conn.prepareStatement(
                            "INSERT INTO pokemonsequipo (nombre, tipo, hp, attack, defense) VALUES (?, ?, ?, ?, ?)");
                    ins.setString(1, pokemonActual);
                    ins.setString(2, tipo);
                    ins.setInt(3, hp);
                    ins.setInt(4, attack);
                    ins.setInt(5, defense);
                    ins.executeUpdate();
                    ins.close();
                    outputArea.appendText("¡Has capturado a " + pokemonActual + "!\n");
                } else {
                    outputArea.appendText("Tu equipo ya tiene 6 Pokémon. No puedes capturar más." +  "\n");
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        } else {
            outputArea.appendText("¡Has fallado al capturar a " + pokemonActual + "!\n");
        }
    }

    @FXML
    void onVolverCaptura(ActionEvent event) throws IOException {
        HelloApplication.changeScene("menu.fxml");
    }
}

