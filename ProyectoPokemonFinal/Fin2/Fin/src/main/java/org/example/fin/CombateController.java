package org.example.fin;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.net.URL;

public class CombateController {
    private Pokemon pokemon1;
    private Pokemon pokemon2;
    private Combate combate;

    @FXML private ImageView pokemon1ImageView;
    @FXML private ImageView pokemon2ImageView;

    @FXML private Label pokemon1NameLabel;
    @FXML private Label pokemon2NameLabel;

    @FXML private Label pokemon1HpLabel;
    @FXML private Label pokemon2HpLabel;

    @FXML private Button attackButton;
    @FXML private Button defenseButton;
    @FXML private Button enemyAttackButton;
    @FXML private Button enemyDefenseButton;

    @FXML private TextArea outputArea;

    public void setPokemons(Pokemon p1, Pokemon p2) {
        this.pokemon1 = p1;
        this.pokemon2 = p2;
        this.combate = new Combate(pokemon1, pokemon2);
        pokemon1NameLabel.setText(pokemon1.getNombre ());
        pokemon2NameLabel.setText(pokemon2.getNombre());
        String path1 = "/org/example/fin/Imgpokemons/" + pokemon1.getNombre() + ".png";
        String path2 = "/org/example/fin/Imgpokemons/" + pokemon2.getNombre() + ".png";
        // Intenta obtener URL
        URL url1 = getClass().getResource(path1);
        URL url2 = getClass().getResource(path2);

        // Si lo encuentra, carga la imagen
        if (url1 != null) {
            pokemon1ImageView.setImage(new Image(url1.toString()));
        }
        if (url2 != null) {
            pokemon2ImageView.setImage(new Image(url2.toString()));
        }
        updateHpLabels();
        String msg = "¡Comienza el combate entre " + pokemon1.getNombre()
                + " y " + pokemon2.getNombre() + "!\n";
        outputArea.appendText(msg);

    }


    private void updateHpLabels() {
        pokemon1HpLabel.setText("HP: " + pokemon1.getHp());
        pokemon2HpLabel.setText("HP: " + pokemon2.getHp());
    }


    @FXML
    protected void onEnemyAttack(ActionEvent event) {
        int dano = combate.realizarAtaque(pokemon2, pokemon1);
        pokemon1HpLabel.setText(String.valueOf(pokemon1.getHp()));
        String msg = "El enemigo ataca y causa " + dano + " de daño.\n";
        outputArea.appendText(msg);
        checkEnd();
    }

    @FXML
    protected void onEnemyDefend(ActionEvent event) {
        int recup = combate.realizarDefensa(pokemon2);
        pokemon2HpLabel.setText(String.valueOf(pokemon2.getHp()));
        String msg = "El enemigo se defiende y recupera " + recup + " HP.\n";
        outputArea.appendText(msg);
        enemyDefenseButton.setDisable(true);
    }

    @FXML
    protected void onAttack(ActionEvent event) {
        int dano = combate.realizarAtaque(pokemon1, pokemon2);
        pokemon2HpLabel.setText(String.valueOf(pokemon2.getHp()));
        String msg = "Atacas y causas " + dano + " de daño.\n";
        outputArea.appendText(msg);
        defenseButton.setDisable(true);
        checkEnd();
    }

    @FXML
    protected void onDefend(ActionEvent event) {
        int recup = combate.realizarDefensa(pokemon1);
        pokemon1HpLabel.setText(String.valueOf(pokemon1.getHp()));
        String msg = "Te defiendes y recuperas " + recup + " HP.\n";
        outputArea.appendText(msg);
        defenseButton.setDisable(true);
    }

    private void endCombat() {
        String winner = combate.getWinner().getNombre();
        String msg = "¡Combate finalizado! Ha ganado: " + winner + "\n";
        outputArea.appendText(msg);

        attackButton.setDisable(true);
        defenseButton.setDisable(true);
        enemyAttackButton.setDisable(true);
        enemyDefenseButton.setDisable(true);
    }

    private void checkEnd() {
        if (combate.isFinished()) {
            endCombat();
        }
    }

}

