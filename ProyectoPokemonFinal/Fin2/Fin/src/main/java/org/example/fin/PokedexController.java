package org.example.fin;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javafx.fxml.Initializable;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;

public class PokedexController implements Initializable {
    private static final String DB_URL      = "jdbc:mysql://localhost:3306/fin";
    private static final String DB_USER     = "root";
    private static final String DB_PASSWORD = "2004Jjaa";

    private Pokedex pokedex = new Pokedex();

    @FXML private ImageView imgPokemon;

    @FXML private Button btnAcualizar;
    @FXML private Button btnAnadir;
    @FXML private Button btnBorrar;
    @FXML private Button btnLimpiar;
    @FXML private Button btnAnadirEquipo;
    @FXML private Button btnVolverPokedex;

    @FXML private TableColumn<Pokemon, Integer>colAttack;
    @FXML private TableColumn<Pokemon, Integer>colDefense;
    @FXML private TableColumn<Pokemon, Integer>colHp;
    @FXML private TableColumn<Pokemon, Integer>colId;
    @FXML private TableColumn<Pokemon, String>colNombre;
    @FXML private TableColumn<Pokemon, String>colTipo;
    @FXML private TableView<Pokemon>tblPokemons;

    @FXML private TextField txtNombre;
    @FXML private TextField txtAttack;
    @FXML private TextField txtDefense;
    @FXML private TextField txtHp;
    @FXML private TextField txtId;
    @FXML private TextField txtTipo;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        ObservableList<Pokemon> list = pokedex.consultarFx();
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        colHp.setCellValueFactory(new PropertyValueFactory<>("hp"));
        colAttack.setCellValueFactory(new PropertyValueFactory<>("attack"));
        colDefense.setCellValueFactory(new PropertyValueFactory<>("defense"));
        tblPokemons.setItems(list);
    }

    @FXML
    void callbackActualizar(ActionEvent event) {
        Pokemon pokemon = new Pokemon();
        pokemon.setId(Integer.parseInt(txtId.getText()));
        pokemon.setNombre(txtNombre.getText());
        pokemon.setTipo(txtTipo.getText());
        pokemon.setHp(Integer.parseInt(txtHp.getText()));
        pokemon.setAttack(Integer.parseInt(txtAttack.getText()));
        pokemon.setDefense(Integer.parseInt(txtDefense.getText()));

        pokedex.modificar(pokemon);
        tblPokemons.setItems(pokedex.consultarFx());
    }

    @FXML
    void callbackAnadir(ActionEvent event) {
        Pokemon pokemon = new Pokemon();
        pokemon.setNombre(txtNombre.getText());
        pokemon.setTipo(txtTipo.getText());
        pokemon.setHp(Integer.parseInt(txtHp.getText()));
        pokemon.setAttack(Integer.parseInt(txtAttack.getText()));
        pokemon.setDefense(Integer.parseInt(txtDefense.getText()));

        pokedex.insertar(pokemon);
        tblPokemons.setItems(pokedex.consultarFx());
    }

    @FXML
    void callbackBorrar(ActionEvent event) {
        int id = Integer.parseInt(txtId.getText());
        pokedex.eliminar(id);
        tblPokemons.setItems(pokedex.consultarFx());
    }

    @FXML
    void callbackLimpiar(ActionEvent event) {
        txtId.clear();
        txtNombre.clear();
        txtTipo.clear();
        txtHp.clear();
        txtAttack.clear();
        txtDefense.clear();
    }

    @FXML
    void callbackTabla(MouseEvent event) {
        Pokemon pokemon = tblPokemons.getSelectionModel().getSelectedItem();
        if (pokemon != null) {
            txtId.setText(String.valueOf(pokemon.getId()));
            txtNombre.setText(pokemon.getNombre());
            txtTipo.setText(pokemon.getTipo());
            txtHp.setText(String.valueOf(pokemon.getHp()));
            txtAttack.setText(String.valueOf(pokemon.getAttack()));
            txtDefense.setText(String.valueOf(pokemon.getDefense()));

            try {
                String path = "/org/example/fin/Imgpokemons/" + pokemon.getNombre() + ".png";
                Image img = new Image(getClass().getResourceAsStream(path));
                imgPokemon.setImage(img);
            } catch (Exception e) {
                imgPokemon.setImage(null);
            }
        }
    }

    @FXML
    void callbackAnadirEquipo(ActionEvent event) {
        Pokemon seleccionado = tblPokemons.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            return;
        }

        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            String sqlCount = "SELECT COUNT(*) FROM pokemonsequipo";
            int total;
            try (PreparedStatement psCount = conn.prepareStatement(sqlCount);
                 ResultSet rs = psCount.executeQuery()) {
                rs.next();
                total = rs.getInt(1);
            }

            if (total < 6) {
                String sqlInsert =
                        "INSERT INTO pokemonsequipo (id, nombre, tipo, hp, attack, defense) VALUES (?,?,?,?,?,?)";
                try (PreparedStatement psIns = conn.prepareStatement(sqlInsert)) {
                    psIns.setInt(1, seleccionado.getId());
                    psIns.setString(2, seleccionado.getNombre());
                    psIns.setString(3, seleccionado.getTipo());
                    psIns.setInt(4, seleccionado.getHp());
                    psIns.setInt(5, seleccionado.getAttack());
                    psIns.setInt(6, seleccionado.getDefense());
                    psIns.executeUpdate();
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void onVolverPokedex(ActionEvent event) throws IOException {
        HelloApplication.changeScene("menu.fxml");
    }
}
