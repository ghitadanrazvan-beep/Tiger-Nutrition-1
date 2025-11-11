package com.example.tigernutritionandroid;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Day {
    public String date;
    private List<Meal> meals = new ArrayList<>();
    private Macros macros = new Macros();
    private Micros micros = new Micros();
    private static class Recommendations{
        public static Macros macros = new Macros(50,275,78);
        private final static Map<Micronutrient, Double> requirements = new HashMap<>(){{
            put(Micronutrient.CALCIUM,1000.0);put(Micronutrient.IRON,13.0);put(Micronutrient.MAGNESIUM,420.0);
            put(Micronutrient.PHOSPHORUS,1250.0);put(Micronutrient.POTASSIUM,3500.0);put(Micronutrient.SODIUM,2300.0);
            put(Micronutrient.ZINC,11.0);put(Micronutrient.COPPER,0.9);put(Micronutrient.MANGANESE,2.3);
            put(Micronutrient.SELENIUM,0.055);put(Micronutrient.IODINE,0.150);put(Micronutrient.VITAMIN_B1_THIAMINE,1.2);
            put(Micronutrient.VITAMIN_B2_RIBOFLAVIN,1.3);put(Micronutrient.VITAMIN_B3_NIACIN,16.0);put(Micronutrient.VITAMIN_B6_PYRIDOXINE,1.7);
            put(Micronutrient.VITAMIN_B7_BIOTIN,0.030);put(Micronutrient.VITAMIN_B5_PANTOTHENIC_ACID,5.0);put(Micronutrient.VITAMIN_B9_FOLATE,0.200);
            put(Micronutrient.VITAMIN_B12_COBALAMIN,0.0024);put(Micronutrient.VITAMIN_A,0.900);put(Micronutrient.VITAMIN_D,0.020);
            put(Micronutrient.VITAMIN_E,15.0);put(Micronutrient.VITAMIN_K,0.100);put(Micronutrient.CHOLINE,550.0);put(Micronutrient.VITAMIN_C,90.0);
        }};
    }

    public Day() {
    }

    public Day(String date){
        this.date = date;
    }

    public void addMeal(Meal meal){
        meals.add(meal);
        double portion = meal.portion;
        for(var i : meal.getIngredients()){
            macros.updateMacros(i,portion);
            micros.updateMicros(i,portion);
        }
    }

    public void addMeal(Meal meal, double portion){
        meals.add(meal);
        for(var i : meal.getIngredients()){
            macros.updateMacros(i,portion);
            micros.updateMicros(i,portion);
        }
    }


    @Override
    public String toString() {
        return "\tDay total: \n" +
                 macros + "\n" + micros;
    }

}

