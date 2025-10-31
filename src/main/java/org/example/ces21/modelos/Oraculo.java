package org.example.ces21.modelos;

import java.util.ArrayDeque;
import java.util.Deque;

public class Oraculo {
    private final String nombre;
    private final Rangos rango;
    private final Panteones panteon;
    private final Deque<Heroe> heroes = new ArrayDeque<>();
    private final int misionesCompletadas;

    public Oraculo(String nombre, Rangos rango, Panteones panteon, int misionesCompletadas) {
        this.nombre = nombre;
        this.rango = rango;
        this.panteon = panteon;
        this.misionesCompletadas = misionesCompletadas;
    }

    public String obtenerNombre() { return nombre; }
    public Rangos obtenerRango() { return rango; }
    public Panteones obtenerPanteon() { return panteon; }
    public Deque<Heroe> obtenerHeroes() { return heroes; }
    public int obtenerMisionesCompletadas() { return misionesCompletadas; }

    public void agregarHeroe(Heroe h) { heroes.add(h); }
}
