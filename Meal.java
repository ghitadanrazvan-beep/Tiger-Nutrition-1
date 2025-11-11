package com.example.tigernutritionandroid;

import java.util.List;

public class Meal {

    public String name;
    private List<Ingredient> ingredients;
    private Macros macros = new Macros();
    private Micros micros = new Micros();
    double portion = 1;

    public Meal(String name, List<Ingredient> ingredients) {
        this.name = name;
        this.ingredients = ingredients;
        for(Ingredient l : ingredients){
            macros.updateMacros(l);
            micros.updateMicros(l);
        }


    }

    public Meal(String name, List<Ingredient> ingredients, double portion) {
        this.name = name;
        this.ingredients = ingredients;
        this.portion = portion;
        for (Ingredient l : ingredients) {
            macros.updateMacros(l,portion);
            micros.updateMicros(l,portion);
        }

    }

    public void addIngredient(Ingredient newIngredient){
        macros.updateMacros(newIngredient);
        micros.updateMicros(newIngredient);
        ingredients.add(newIngredient);
    }

    public List<Ingredient> getIngredients() {
        return ingredients;
    }

    public Macros getMacros() {
        return macros;
    }

    public Micros getMicros() {
        return micros;
    }

    @Override
    public String toString() {
        return "\t\t" + name + "\n\tmacros: \n" + macros +
                "\n\tmicros: \n" + micros;
    }
}

