# Pokémon JavaFX

**Pokémon JavaFX** es un juego interactivo inspirado en los clásicos juegos de Pokémon, desarrollado en **Java** utilizando **JavaFX** para la interfaz gráfica y una **base de datos** para gestionar la información de los Pokémon.  

---

## Funcionalidades

- **Registro y login** de jugadores.
- **Gestión del equipo de Pokémon** del jugador.
- **Combates Pokémon** con sistema de tipos y movimientos.
- **Captura de Pokémon** para aumentar tu colección.
- **Subida de nivel y experiencia** para mejorar las estadísticas.
- **Sistema de entrenamiento y curación** de tus Pokémon.
- **Base de datos** que almacena información de Pokémon de primera generación, incluyendo tipos, estadísticas, generación y si son legendarios.

---

## Tecnologías utilizadas

- **Lenguaje:** Java
- **Interfaz gráfica:** JavaFX
- **Base de datos:** MySQL / Oracle / MariaDB (según tu configuración)
- **IDE recomendado:** IntelliJ IDEA o Eclipse

---

## Estructura del proyecto

- **Clases principales:**
  - `Pokemon`: atributos y métodos de cada Pokémon.
  - `Movimiento`: gestiona los ataques y habilidades.
  - `Pokedex`: CRUD de todos los pokemon.
  - `Combate`: lógica de batalla entre Pokémon.
  - `Equipo`: CRUD con el equipo selecionado.
  -  `Captura`: Genera pokemons aleatorios con probabilidad de captura para añadir al equipo .
- **Pantallas principales:**
  - Login / Registro
  - Menú principal
  - Equipo del jugador
  - Combate
  - Pokedex
  - Captura de Pokémon
  

---

## Cómo ejecutar el proyecto

1. Clonar el repositorio:
   ```bash
   git clone https://github.com/javigalii/pokemon-javafx.git
