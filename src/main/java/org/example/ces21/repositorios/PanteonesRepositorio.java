package org.example.ces21.repositorios;

import org.example.ces21.modelos.*;
import org.springframework.stereotype.Repository;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Random;
import java.util.Stack;

@Repository
public class PanteonesRepositorio {
    private final Stack<Heroe> heroesStack = new Stack<>();
    private final Oraculo oraculoLider;

    public PanteonesRepositorio() {
        Random random = new Random(42); 
    Panteones[] panteones = Panteones.values();
    Rangos[] rangos = Rangos.values();
        // Nombres de los héroes
        String[] nombres = {
            "Hercules", "Perseo", "Aquiles", "Ulises",
            "Thor", "Zeus", "Ra", "Quetzalcoatl"
        };

        for (int i = 0; i < 5; i++) {
            String nombre = nombres[i];
            Rangos rangoAleatorio = rangos[random.nextInt(rangos.length)];
            Panteones panteonAleatorio = panteones[random.nextInt(panteones.length)];

            Heroe p = new Heroe(nombre, rangoAleatorio, panteonAleatorio);
            for (int j = 0; j < 5; j++) {
                p.agregarBendiciones(10 + random.nextInt(111)); 
            }
            heroesStack.push(p);
        }

    // Oráculos / actúa como líder
    String[] oraculos = {"Oraculo-Delphi", "Pythia-01", "Sibila-Ω", "Amun-Oracle"};
    String oraculoNombre = oraculos[random.nextInt(oraculos.length)];
    Panteones oraculoPanteon = panteones[random.nextInt(panteones.length)];
    oraculoLider = new Oraculo(oraculoNombre, Rangos.CAMPEON, oraculoPanteon, 10 + random.nextInt(11));

        Deque<Heroe> dequeHeroes = new ArrayDeque<>(heroesStack);
        for (Heroe p : dequeHeroes) {
            oraculoLider.agregarHeroe(p);
        }
    }

    public Stack<Heroe> obtenerHeroesStack() { return heroesStack; }
    public Oraculo obtenerOraculoLider() { return oraculoLider; }
}
