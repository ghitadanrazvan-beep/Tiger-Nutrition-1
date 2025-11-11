package com.example.tigernutritionandroid;

public class Ingredient {

    public Foods food;
    public double quantity;



    public Ingredient(Foods food, double qt) {
        this.food = food;
        this.quantity = qt;
    }


    public Foods getFood() {
        return food;
    }

    public String getFoodName(){
        return food.getName();
    }

    public double getQuantity(){
        return quantity;
    }
}

