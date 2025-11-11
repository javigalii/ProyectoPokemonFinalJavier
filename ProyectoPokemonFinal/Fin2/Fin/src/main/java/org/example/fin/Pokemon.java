package org.example.fin;

public class Pokemon {
    private int id;
    private String nombre;
    private String tipo;
    private int hp;
    private int attack;
    private int defense;

    public Pokemon() {}

    public Pokemon(String nombre, String tipo,
                   int hp, int attack, int defense) {
        this.id = 0;
        this.nombre = nombre;
        this.tipo = tipo;
        this.hp = hp;
        this.attack= attack;
        this.defense = defense;
    }

    public Pokemon(int id, String nombre, String tipo,
                   int hp, int attack, int defense) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.hp = hp;
        this.attack= attack;
        this.defense = defense;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public int getAttack() {
        return attack;
    }

    public void setAttack(int attack) {
        this.attack = attack;
    }

    public int getDefense() {
        return defense;
    }

    public void setDefense(int defense) {
        this.defense = defense;
    }

    @Override
    public String toString() {
        return "Pokemon: " +
                "nombre:" + nombre +
                ", tipo:" + tipo +
                ", hp:" + hp +
                ", attack:" + attack +
                ", defense:" + defense;
    }


}