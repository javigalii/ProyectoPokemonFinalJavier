package org.example.fin;

public class Combate {
    private Pokemon pokemon1;
    private Pokemon pokemon2;

    public Combate(Pokemon pokemon1, Pokemon pokemon2) {
        this.pokemon1 = pokemon1;
        this.pokemon2 = pokemon2;
    }


    public int realizarAtaque(Pokemon atacante, Pokemon defensor) {
        // factor aleatorio entre 0.65 y 0.90
        double aleatorio = 0.65 + Math.random() * 0.25;
        int ataqueEfectivo = (int) Math.round(atacante.getAttack() * aleatorio);

        // mitigación: 30% de la defensa del defensor
        int mitigacion = (int) Math.round(defensor.getDefense() * 0.3);

        // daño final, como mínimo 1
        int dano = Math.max(ataqueEfectivo - mitigacion, 1);

        // aplica el daño
        defensor.setHp(Math.max(defensor.getHp() - dano, 0));
        return dano;
    }


    public int realizarDefensa(Pokemon defensor) {
        int recuperacion = defensor.getDefense() / 5;
        defensor.setHp(defensor.getHp() + recuperacion);
        return recuperacion;
    }


    public boolean isFinished() {
        return pokemon1.getHp() <= 0 || pokemon2.getHp() <= 0;
    }

    public Pokemon getWinner() {
        if (pokemon1.getHp() <= 0) return pokemon2;
        if (pokemon2.getHp() <= 0) return pokemon1;
        return null;
    }
}
