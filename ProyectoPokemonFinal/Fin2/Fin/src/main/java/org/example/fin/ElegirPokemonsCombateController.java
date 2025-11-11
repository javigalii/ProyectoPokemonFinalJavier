package org.example.fin;

import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class ElegirPokemonsCombateController implements Initializable {

    @FXML private TextField txtMisPokemons;
    @FXML private TextField txtEnemigos;

    @FXML private ImageView imgMiPokemon;
    @FXML private ImageView imgEnemigo;

    @FXML private ComboBox<Pokemon> pokemon1ComboBox;
    @FXML private ComboBox<Pokemon> pokemon2ComboBox;

    @FXML private TableView<Pokemon> tblMiEquipo2;
    @FXML private TableColumn<Pokemon, Integer> colId2;
    @FXML private TableColumn<Pokemon, String>  colNombre2;
    @FXML private TableColumn<Pokemon, String>  colTipo2;
    @FXML private TableColumn<Pokemon, Integer> colHp2;
    @FXML private TableColumn<Pokemon, Integer> colAttack2;
    @FXML private TableColumn<Pokemon, Integer> colDefense2;

    @FXML private TableView<Pokemon> tblEnemigos;
    @FXML private TableColumn<Pokemon, Integer> colId1;
    @FXML private TableColumn<Pokemon, String>  colNombre1;
    @FXML private TableColumn<Pokemon, String>  colTipo1;
    @FXML private TableColumn<Pokemon, Integer> colHp1;
    @FXML private TableColumn<Pokemon, Integer> colAttack1;
    @FXML private TableColumn<Pokemon, Integer> colDefense1;

    @FXML private Button btnMiPokemon;
    @FXML private Button btnPokemonEnemigo;
    @FXML private Button btnVolverCombate;


    private Pokemon selectedMiPokemon;
    private Pokemon selectedPokemonEnemigo;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        colId2.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().getId()));
        colNombre2.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getNombre()));
        colTipo2.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getTipo()));
        colHp2.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().getHp()));
        colAttack2.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().getAttack()));
        colDefense2.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().getDefense()));

        colId1.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().getId()));
        colNombre1.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getNombre()));
        colTipo1.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getTipo()));
        colHp1.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().getHp()));
        colAttack1.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().getAttack()));
        colDefense1.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().getDefense()));

        cargarMisPokemons();
        cargarPokemonsEnemigos();
    }


    private void cargarMisPokemons() {
        MiEquipo dao = new MiEquipo();
        ObservableList<Pokemon> lista = dao.consultarFx();
        tblMiEquipo2.setItems(lista);
        tblMiEquipo2.getSelectionModel().selectedItemProperty().addListener((obs, viejo, nuevo) -> {
            if (nuevo != null) {
                String ruta = "/org/example/fin/Imgpokemons/" + nuevo.getNombre().toLowerCase() + ".png";
                Image img = new Image(getClass().getResourceAsStream(ruta));
                imgMiPokemon.setImage(img);
            }
        });
    }

    private void cargarPokemonsEnemigos() {
        Pokedex dao = new Pokedex();
        ObservableList<Pokemon> lista = dao.consultarFx();
        tblEnemigos.setItems(lista);
        tblEnemigos.getSelectionModel().selectedItemProperty().addListener((obs, viejo, nuevo) -> {
            if (nuevo != null) {
                String ruta = "/org/example/fin/Imgpokemons/" + nuevo.getNombre().toLowerCase() + ".png";
                Image img = new Image(getClass().getResourceAsStream(ruta));
                imgEnemigo.setImage(img);
            }
        });
    }

    @FXML
    private void callbackTablaMiEquipo(MouseEvent event) {
        selectedMiPokemon = tblMiEquipo2.getSelectionModel().getSelectedItem();
    }

    @FXML
    private void callbackTablaEnemigos(MouseEvent event) {
        selectedPokemonEnemigo = tblEnemigos.getSelectionModel().getSelectedItem();
    }

    @FXML
    private void onMiPokemon(ActionEvent event) {
        Pokemon seleccionado = tblMiEquipo2.getSelectionModel().getSelectedItem();
        if (seleccionado != null) {
            pokemon1ComboBox.setValue(seleccionado);
        }
    }

    @FXML
    private void onPokemonEnemigo(ActionEvent event) {
        Pokemon seleccionado = tblEnemigos.getSelectionModel().getSelectedItem();
        if (seleccionado != null) {
            pokemon2ComboBox.setValue(seleccionado);
        }
    }


    @FXML
    private void onCombate(ActionEvent event) throws IOException {
        Pokemon p1 = pokemon1ComboBox.getValue();
        Pokemon p2 = pokemon2ComboBox.getValue();

        URL fxmlUrl = getClass().getResource("/org/example/fin/combate.fxml");

        FXMLLoader loader = new FXMLLoader(fxmlUrl);
        Parent root = loader.load();

        CombateController controller = loader.getController();
        controller.setPokemons(p1, p2);

        Stage stage = new Stage();
        stage.setTitle("Combate");
        stage.setScene(new Scene(root));
        stage.show();
    }

    @FXML
    void onVolverCombate(ActionEvent event) throws IOException {
        HelloApplication.changeScene("menu.fxml");
    }

}
