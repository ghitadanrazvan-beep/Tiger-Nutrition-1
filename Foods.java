package com.example.tigernutritionandroid;

import java.util.ArrayList;
import java.util.HashMap;

public class Foods {

    private final String name;
    private final double quantity;
    private final Macros macros;
    private  Micros micros;

    public static ArrayList<Foods> allFoods = new ArrayList<>();


    public Foods(String name, double quantity, Macros macros, Micros micros) {
        this.name = name;
        this.quantity = quantity;
        this.micros = micros;
        this.macros = macros;
    }

    public Foods(String name, double quantity,
                 double protein, double carbs, double fat,
                 double Ca, double Fe, double Mg, double P, double K,
                 double Na, double Zn, double Cu, double Mn, double I, double Se,
                 double vitC, double thia, double ribo, double niac, double pant,
                 double vitB6, double biot, double fola, double chol, double vitB12,
                 double vitA, double vitE, double vitD , double vitK){
        this.name = name;
        this.quantity = quantity;
        this.micros = new Micros(new HashMap<>(){{
            put(Micronutrient.CALCIUM,Ca);put(Micronutrient.IRON,Fe);put(Micronutrient.MAGNESIUM,Mg);
            put(Micronutrient.PHOSPHORUS,P);put(Micronutrient.POTASSIUM,K);put(Micronutrient.SODIUM,Na);put(Micronutrient.ZINC,Zn);
            put(Micronutrient.COPPER,Cu);put(Micronutrient.MANGANESE,Mn);put(Micronutrient.IODINE,I);put(Micronutrient.SELENIUM,Se);
            put(Micronutrient.VITAMIN_C,vitC);put(Micronutrient.VITAMIN_B1_THIAMINE,thia);put(Micronutrient.VITAMIN_B2_RIBOFLAVIN,ribo);
            put(Micronutrient.VITAMIN_B3_NIACIN,niac);put(Micronutrient.VITAMIN_B5_PANTOTHENIC_ACID,pant);put(Micronutrient.VITAMIN_B6_PYRIDOXINE,vitB6);
            put(Micronutrient.VITAMIN_B7_BIOTIN,biot);put(Micronutrient.VITAMIN_B9_FOLATE,fola);put(Micronutrient.CHOLINE,chol);
            put(Micronutrient.VITAMIN_B12_COBALAMIN,vitB12);put(Micronutrient.VITAMIN_A,vitA);put(Micronutrient.VITAMIN_E,vitE);
            put(Micronutrient.VITAMIN_D,vitD);put(Micronutrient.VITAMIN_K,vitK);
        }});
        this.macros = new Macros(protein,carbs,fat);
    }

    public Foods(String name, double quantity,
                 double protein, double carbs, double fat,
                 double Ca, double Fe, double Mg, double P, double K,
                 double Na, double Zn, double Cu, double Mn, double I, double Se,
                 double vitC, double thia, double ribo, double niac, double pant,
                 double vitB6, double biot, double fola, double chol, double vitB12,
                 double vitA, double vitE, double vitD , double vitK, double fiber){
        this.name = name;
        this.quantity = quantity;
        this.micros = new Micros(new HashMap<>(){{
            put(Micronutrient.CALCIUM,Ca);put(Micronutrient.IRON,Fe);put(Micronutrient.MAGNESIUM,Mg);
            put(Micronutrient.PHOSPHORUS,P);put(Micronutrient.POTASSIUM,K);put(Micronutrient.SODIUM,Na);put(Micronutrient.ZINC,Zn);
            put(Micronutrient.COPPER,Cu);put(Micronutrient.MANGANESE,Mn);put(Micronutrient.IODINE,I);put(Micronutrient.SELENIUM,Se);
            put(Micronutrient.VITAMIN_C,vitC);put(Micronutrient.VITAMIN_B1_THIAMINE,thia);put(Micronutrient.VITAMIN_B2_RIBOFLAVIN,ribo);
            put(Micronutrient.VITAMIN_B3_NIACIN,niac);put(Micronutrient.VITAMIN_B5_PANTOTHENIC_ACID,pant);put(Micronutrient.VITAMIN_B6_PYRIDOXINE,vitB6);
            put(Micronutrient.VITAMIN_B7_BIOTIN,biot);put(Micronutrient.VITAMIN_B9_FOLATE,fola);put(Micronutrient.CHOLINE,chol);
            put(Micronutrient.VITAMIN_B12_COBALAMIN,vitB12);put(Micronutrient.VITAMIN_A,vitA);put(Micronutrient.VITAMIN_E,vitE);
            put(Micronutrient.VITAMIN_D,vitD);put(Micronutrient.VITAMIN_K,vitK);
        }});
        this.macros = new Macros(protein,carbs,fat,fiber);
    }

    public Foods(String name, double qt, ArrayList<Ingredient> ingredients){
        this.name = name;
        this.quantity = qt;
        this.macros = new Macros();
        this.micros = new Micros();
        double checkQuantity = 0;
        double portion = 100/qt;
        for(Ingredient i : ingredients){
            this.macros.updateMacros(i,portion);
            this.micros.updateMicros(i,portion);
            checkQuantity+= i.quantity;
        }
        if(checkQuantity!= quantity){
            System.out.println("Error! Individual items quantity does not match overall quantity.");
        }
    }

    public static Foods getByName(String name){
        for(Foods f: allFoods){
            if(name.equals(f.name)){
                return f;
            }
        }
        return null;
    }
    public Macros getMacros() {
        return macros;
    }

    public void setMicros(Micros micros) {
        this.micros = micros;
    }

    public Micros getMicros() {
        return micros;
    }

    public String getName() {
        return name;
    }

    public double getQuantity() {
        return quantity;
    }

    @Override
    public String toString() {
        return name  +
                ", quantity=" + quantity + 'g' + '\n' + "\t" +
                "Macronutrients" + '\n'  +  macros + '\n' + "\t" +
                "Micronutrients" + '\n' + micros;
    }


}
