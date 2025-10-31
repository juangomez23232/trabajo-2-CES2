package org.example.ces21.controladores;

import org.example.ces21.modelos.*;
import org.example.ces21.repositorios.PanteonesRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Controller
public class PanteonesControlador {

    @Autowired
    private PanteonesRepositorio repositorio;

    @GetMapping("/sector1")
    public String sector1(Model modelo) {
    List<String> resumen = repositorio.obtenerHeroesStack().stream()
        .map(p -> p.obtenerNombre() + " - " + p.obtenerRango() + " - " + p.obtenerPanteon())
        .collect(Collectors.toList());
    Oraculo r = repositorio.obtenerOraculoLider();
    modelo.addAttribute("resumenHeroes", resumen);
    modelo.addAttribute("oraculoNombre", r.obtenerNombre());
    modelo.addAttribute("oraculoRango", r.obtenerRango());
    modelo.addAttribute("oraculoPanteon", r.obtenerPanteon());
        return "sector1";
    }

    @GetMapping("/sector2")
    public String sector2(Model modelo) {
    List<String> desdeStack = repositorio.obtenerHeroesStack().stream()
        .map(p -> p.obtenerNombre() + " - " + p.obtenerRango() + " - " + p.obtenerPanteon())
                .collect(Collectors.toList());

        Deque<Heroe> deque = repositorio.obtenerOraculoLider().obtenerHeroes();
        List<String> desdeDeque = new ArrayList<>();
        Iterator<Heroe> it = deque.iterator();
        while (it.hasNext()) {
            Heroe p = it.next();
            desdeDeque.add(p.obtenerNombre() + " - " + p.obtenerRango() + " - " + p.obtenerPanteon());
        }

        modelo.addAttribute("desdeStack", desdeStack);
        modelo.addAttribute("desdeDeque", desdeDeque);
        return "sector2";
    }

    @GetMapping("/sector3")
    public String sector3(Model modelo) {
    Deque<Heroe> deque = repositorio.obtenerOraculoLider().obtenerHeroes();
    List<String> heroesOlimpo = deque.stream()
        .filter(p -> p.obtenerPanteon() == Panteones.OLIMPICO)
        .map(Heroe::obtenerNombre)
        .collect(Collectors.toList());

    modelo.addAttribute("heroesOlimpo", heroesOlimpo);
        return "sector3";
    }

    @GetMapping("/sector4")
    public String sector4(Model modelo) {
    Function<Heroe, Integer> funcionSumar = Heroe::sumarBendiciones;
    List<String> totales = repositorio.obtenerHeroesStack().stream()
        .map(p -> p.obtenerNombre() + ": " + funcionSumar.apply(p))
        .collect(Collectors.toList());

        modelo.addAttribute("totales", totales);
        return "sector4";
    }

    @GetMapping("/sector5")
    public String sector5(Model modelo) {
    Heroe ejemplo = repositorio.obtenerHeroesStack().peek();
    Function<Heroe, Integer> funcion = Heroe::sumarBendiciones;
        int total = ejemplo.verTotalBendiciones(funcion);

        modelo.addAttribute("ejemploNombre", ejemplo.obtenerNombre());
        modelo.addAttribute("ejemploTotal", total);
        return "sector5";
    }
}
