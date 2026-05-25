package br.unifor.unipizza.repository;

import java.util.ArrayList;
import java.util.Arrays;

import br.unifor.unipizza.model.Pizza;

public class PizzaRepository {
    private ArrayList<Pizza> pizzas = new ArrayList<>(Arrays.asList(
        new Pizza(19.99, "Brotinho Calabresa"),
        new Pizza(99.99, "Picanha")
    ));

    public ArrayList<Pizza> findall() {
        return pizzas;
    }

    public Pizza findbySabor(String sabor) {
        for (Pizza pizza: pizzas)
            if(pizza.getSabor().equals(sabor)) return pizza;

        return null;
    }
    
}
