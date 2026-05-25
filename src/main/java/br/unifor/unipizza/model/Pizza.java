package br.unifor.unipizza.model;

import java.util.List;

public class Pizza {
    private double preco;
    private String sabor;
    private String saborSecundario;
    private List<String> ingredientesAdicionais;

    public Pizza(double preco, String sabor) {
        this.preco = preco;
        this.sabor = sabor;
    }

    public void adicionarIngrediente(String ingrediente) {
        ingredientesAdicionais.add(ingrediente);
    }

    @Override
    public String toString() {
        String pizza = sabor;

        if(saborSecundario != null) pizza += " metade " + saborSecundario;

        pizza += "(R$ "+preco+")";

        for (String ingrediente : ingredientesAdicionais) {
            pizza += "\n";
            pizza += "+"+ingrediente;                
        }

        return pizza;
    }

    public double getPreco() {
        return preco;
    }

    public String getSabor() {
        return sabor;
    }

    public String getSaborSecundario() {
        return saborSecundario;
    }

    public List<String> getIngredientesAdicionais() {
        return ingredientesAdicionais;
    }

    
}
