package org.example.ces21.modelos;

import java.util.Stack;
import java.util.function.Function;

public class Heroe {
    private final String nombre;
    private final Rangos rango;
        private final Panteones panteon;
    private final Stack<Integer> bendiciones = new Stack<>();

        public Heroe(String nombre, Rangos rango, Panteones panteon) {
        this.nombre = nombre;
        this.rango = rango;
            this.panteon = panteon;
    }

    public String obtenerNombre() { return nombre; }
    public Rangos obtenerRango() { return rango; }
        public Panteones obtenerPanteon() { return panteon; }
    public Stack<Integer> obtenerBendiciones() { return bendiciones; }

    public void agregarBendiciones(int bendicionesPartida) {
        bendiciones.push(bendicionesPartida);
    }

    public static Integer sumarBendiciones(Heroe h) {
        return h.bendiciones.stream().mapToInt(Integer::intValue).sum();
    }

    public int verTotalBendiciones(Function<Heroe, Integer> funcion) {
        int total = funcion.apply(this);
        System.out.println("Total de bendiciones del héroe " + nombre + " = " + total);
        return total;
    }
}
