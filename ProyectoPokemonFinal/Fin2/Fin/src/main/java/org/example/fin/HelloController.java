package org.example.fin;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;


public class HelloController implements Initializable {

    @FXML private TextField txtNombre;
    @FXML private PasswordField txtPassword;

    @FXML private Label lblMensaje;
    @FXML private Label lblMensajeAdd;

    @FXML private Button btnCaptura;
    @FXML private Button btnCombatir;
    @FXML private Button btnLogin;
    @FXML private Button btnMiEquipo;
    @FXML private Button btnPokedex;


    @FXML
    void onCaptura(ActionEvent event) throws IOException {
        HelloApplication.changeScene("captura.fxml");
    }

    @FXML
    void onCombatir(ActionEvent event) throws IOException {
        HelloApplication.changeScene("elegirpokemonscombate.fxml");

    }

    @FXML
    void onMiEquipo(ActionEvent event) throws Exception {
        HelloApplication.changeScene("equipo.fxml");
    }

    @FXML
    void onPokedex(ActionEvent event) throws IOException {
        HelloApplication.changeScene("pokedex.fxml");

    }

    @FXML
    void onLogin(ActionEvent event) throws IOException {
        if ("Javi".equals(txtNombre.getText()) && "123".equals(txtPassword.getText())) {
            HelloApplication.changeScene("menu.fxml");
        } else {
            lblMensaje.setText("Error: usuario o contraseña incorrectos.");
        }
    }

    @FXML
    void onVolverLogin(ActionEvent event) throws IOException {
        HelloApplication.changeScene("login.fxml");
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }
}