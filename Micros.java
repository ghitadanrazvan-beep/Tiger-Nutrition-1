package com.example.tigernutritionandroid;
import java.util.HashMap;
import java.util.Map;

public class Micros {
    public HashMap<Micronutrient, Double> micronutrients = new HashMap<>();

    public final static Map<Micronutrient, Double> requirements = new HashMap<>(){{
        put(Micronutrient.CALCIUM,1300.0);put(Micronutrient.IRON,13.0);put(Micronutrient.MAGNESIUM,420.0);
        put(Micronutrient.PHOSPHORUS,1250.0);put(Micronutrient.POTASSIUM,3500.0);put(Micronutrient.SODIUM,2300.0);
        put(Micronutrient.ZINC,11.0);put(Micronutrient.COPPER,0.9);put(Micronutrient.MANGANESE,2.3);
        put(Micronutrient.SELENIUM,0.055);put(Micronutrient.IODINE,0.150);put(Micronutrient.VITAMIN_B1_THIAMINE,1.2);
        put(Micronutrient.VITAMIN_B2_RIBOFLAVIN,1.3);put(Micronutrient.VITAMIN_B3_NIACIN,16.0);put(Micronutrient.VITAMIN_B6_PYRIDOXINE,1.7);
        put(Micronutrient.VITAMIN_B7_BIOTIN,0.030);put(Micronutrient.VITAMIN_B5_PANTOTHENIC_ACID,5.0);put(Micronutrient.VITAMIN_B9_FOLATE,0.200);
        put(Micronutrient.VITAMIN_B12_COBALAMIN,0.0024);put(Micronutrient.VITAMIN_A,0.900);put(Micronutrient.VITAMIN_D,0.020);
        put(Micronutrient.VITAMIN_E,15.0);put(Micronutrient.VITAMIN_K,0.100);put(Micronutrient.CHOLINE,550.0);put(Micronutrient.VITAMIN_C,90.0);
    }};


    Micros(){
        for(var i : Micronutrient.values()){
            micronutrients.put(i,0.0);
        }
    }

    Micros(HashMap<Micronutrient, Double> micros){
        micronutrients.putAll(micros);
    }

    public void updateMicros(Ingredient ingredient){
        for(Micronutrient m : Micronutrient.values()){
            Double mm = ingredient.getFood().getMicros().getMicronutrients().get(m) * ingredient.quantity / 100;
            if(ingredient.getFood().getMicros().getMicronutrients().get(m) != null){
                micronutrients.put(m,mm + micronutrients.get(m));
            }
        }
    }

    public void updateMicros(Ingredient ingredient, double portion){
        for(Micronutrient m : Micronutrient.values()){
            Double mm = ingredient.getFood().getMicros().getMicronutrients().get(m) * ingredient.quantity / 100 * portion;
            if(ingredient.getFood().getMicros().getMicronutrients().get(m) != null){
                micronutrients.put(m,mm + micronutrients.get(m));
            }
        }
    }

    public HashMap<Micronutrient, Double> getMicronutrients() {
        return micronutrients;
    }

    public void setMicronutrients(HashMap<Micronutrient, Double> micronutrients) {
        this.micronutrients = micronutrients;
    }


    @Override
    public String toString() {
        StringBuilder str = new StringBuilder();
        boolean achievedDailyRequirement = false;
        for(var v : Micronutrient.values()){

            double percentComplete = micronutrients.get(v)/ requirements.get(v) * 100;
            if(micronutrients.get(v) > requirements.get(v)){
                achievedDailyRequirement = true;
            }

            str.append(String.format("%-35s",v.name())).append(" ").append(String.format("%-10.4f mg -> ",micronutrients.get(v)))
                    .append(achievedDailyRequirement ? "OK" : "X").append(String.format(" %5.0f %%",percentComplete)).append("\n");

            achievedDailyRequirement = false;

        }
        return str.toString();

    }
}
