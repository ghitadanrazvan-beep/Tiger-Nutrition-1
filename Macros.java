package com.example.tigernutritionandroid;

public class    Macros {

    private  double protein;
    private  double carbohydrate;
    private  double fat;
    private  double kcal;
    private  double fiber;


    public Macros() {
        this.fat = 0;
        this.carbohydrate = 0;
        this.protein = 0;
    }

    public Macros(double protein, double carbohydrate, double fat) {
        this.protein = protein;
        this.carbohydrate = carbohydrate;
        this.fat = fat;
        this.kcal = protein * 4 + carbohydrate * 4 + fat * 9;
    }

    public Macros(double protein, double carbohydrate, double fat, double fiber) {
        this.protein = protein;
        this.carbohydrate = carbohydrate;
        this.fat = fat;
        this.kcal = protein * 4 + carbohydrate * 4 + fat * 9;
        this.fiber = fiber;
    }

    public void updateMacros(Ingredient newIngredient){
        this.protein += newIngredient.food.getMacros().protein * newIngredient.quantity / 100;
        this.fat += newIngredient.food.getMacros().fat * newIngredient.quantity / 100;
        this.carbohydrate += newIngredient.food.getMacros().carbohydrate * newIngredient.quantity / 100;
        this.kcal = carbohydrate * 4 + protein * 4 + fat * 9;
        this.fiber += newIngredient.food.getMacros().getFiber() * newIngredient.quantity / 100;
    }

    public void updateMacros(Ingredient newIngredient, double portion){
        this.protein += newIngredient.food.getMacros().protein * newIngredient.quantity / 100 * portion;
        this.fat += newIngredient.food.getMacros().fat * newIngredient.quantity / 100 * portion;
        this.carbohydrate += newIngredient.food.getMacros().carbohydrate * newIngredient.quantity / 100 * portion;
        this.kcal = carbohydrate * 4 + protein * 4 + fat * 9;
        this.fiber += newIngredient.food.getMacros().getFiber() * newIngredient.quantity / 100 * portion;
    }

    public double getProtein() {
        return protein;
    }

    public double getCarbohydrate() {
        return carbohydrate;
    }

    public double getFat() {
        return fat;
    }

    public double getKcal() {
        return kcal;
    }

    public double getFiber() {
        return fiber;
    }

    public void setProtein(double protein) {
        this.protein = protein;
    }

    public void setCarbohydrate(double carbohydrate) {
        this.carbohydrate = carbohydrate;
    }

    public void setFat(double fat) {
        this.fat = fat;
    }

    public void setKcal(double kcal) {
        this.kcal = kcal;
    }




    @Override
    public String toString() {

        return "protein = %37.0f g %ncarbohydrate = %32.0f g%nfat = %41.0f g%nkcal = %40.1f kcals".formatted(protein,carbohydrate,fat,kcal);
    }
}
