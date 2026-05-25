package br.unifor.unipizza.controller;

import java.util.ArrayList;
import java.util.Arrays;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import br.unifor.unipizza.model.Pizza;


@RestController
public class PizzaController {
    private ArrayList<Pizza> pizzas = new ArrayList<>(Arrays.asList(
        new Pizza(19.99, "Brotinho Calabresa"),
        new Pizza(99.99, "Picanha")
    ));

    @GetMapping("/pizzas")
    public ArrayList<Pizza> getAll() {
        return pizzas;
    }

    @GetMapping("/pizzas/{id}")
    public Pizza getMethodName(@PathVariable String sabor) {
        for (Pizza pizza: pizzas)
            if(pizza.getSabor().equals(sabor)) return pizza;

        return null;
    }
    
    
}
