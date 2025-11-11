package org.example.fin;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import javafx.fxml.Initializable;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.control.cell.PropertyValueFactory;


public class MiEquipoController implements Initializable {

    private MiEquipo miEquipo = new MiEquipo();

    @FXML private ImageView imgPokemon;

    @FXML private TableView<Pokemon> tblMiEquipo;
    @FXML private TableColumn<Pokemon, Integer> colId;
    @FXML private TableColumn<Pokemon, String>  colNombre;
    @FXML private TableColumn<Pokemon, String>  colTipo;
    @FXML private TableColumn<Pokemon, Integer> colHp;
    @FXML private TableColumn<Pokemon, Integer> colAttack;
    @FXML private TableColumn<Pokemon, Integer> colDefense;

    @FXML private Button btnEliminarEquipo;
    @FXML private Button btnOnMiEquipo;
    @FXML private Button btnVolverEquipo;


    private Pokemon seleccionado;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        colHp.setCellValueFactory(new PropertyValueFactory<>("hp"));
        colAttack.setCellValueFactory(new PropertyValueFactory<>("attack"));
        colDefense.setCellValueFactory(new PropertyValueFactory<>("defense"));

        refrescarTabla();
    }

    @FXML
    void callbackTablaEquipo(MouseEvent event) {
        seleccionado = tblMiEquipo.getSelectionModel().getSelectedItem();
        if (seleccionado != null) {
            String path = "/org/example/fin/Imgpokemons/" + seleccionado.getNombre() + ".png";
            try {
                Image img = new Image(getClass().getResourceAsStream(path));
                imgPokemon.setImage(img);
            } catch (Exception e) {
                imgPokemon.setImage(null);
            }

    }
        }

    @FXML
    void callbackEliminarEquipo(ActionEvent event) {
        if (seleccionado == null) {
            return;
        }
        miEquipo.eliminar(seleccionado.getId());
        refrescarTabla();
        seleccionado = null;
    }

    private void refrescarTabla() {
        ObservableList<Pokemon> lista = miEquipo.consultarFx();
        tblMiEquipo.setItems(lista);
    }

    @FXML
    void onVolverEquipo(ActionEvent event) throws IOException {
        HelloApplication.changeScene("menu.fxml");
    }

}
