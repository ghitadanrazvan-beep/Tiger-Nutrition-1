package com.example.tigernutritionandroid;

import android.os.Build;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;

public class DailyLog extends AppCompatActivity {

    private String foodNames[] = {"Bread, white","Chicken, breast","Cherry tomatoes",
            "Lettuce, green leaf","Flour, all purpose, wheat",
            "Flour, soy, full-fat","Corn, canned","Lasagna, pasta mix","Pasta","Potatoes",
            "Rice, white, long-grain, parboiled, dry","Corn Tortilla","Tortilla Chips",
            "Cornflakes, fortified","Puffed Wheat","Whole grain wheat pasta",
            "Ground Beef, 20% fat","Salami, italian, pork","Chicken Thighs, boneless and skinless, raw",
            "Pork, loin, chops,boneless,raw","Pork, cured, bacon, unprepared","Pork, shoulder",
            "Raw chicken wings, meat and skin, raw","Veal, sirloin, lean and fat, raw",
            "Ham, sliced, deli meat (96% lean)","Beef, rib-eye, steak, boneless, raw, choice",
            "Pork, ground, raw","Beef, round, bottom round, lean and fat, raw","Guanciale",
            "Onion","Carrot, raw","Celery, raw","Lettuce, iceberg","Cucumber","Garlic, raw","Parsley, fresh",
            "Onion, red, raw", "Ginger root, raw","Avocado","Cabbage, raw","Pickle Dill","Pepper, red",
            "Spring onion, tops and bulbs, raw","Basil leaves, fresh","Olives","Cilantro (coriander leaves), raw",
            "Cooked raab broccoli",
            "Banana","Orange","Strawberry","Blueberry","Kiwi","Apple","Pineapple raw","Pear, raw",
            "Pomegranate, raw","Blackberry","Raspberry","Grapes",
            "Squid","Shrimp","Mussel","Trout, mixed species, raw","Gilt-head bream","Salmon, raw",
            "Fish, caviar, black and red, granular","Sarimi kaufland","Cod, Atlantic, raw","Eel, raw, mixed species",
            "Seaweed, kelp, raw","Fish, mackerel, salted","Tuna, white",
            "Yogurt 10% fat","Egg, whole","Mozzarella, Low Moisture","Milk, 1%, without added","Parmesan",
            "Cheddar cheese","Sour cream","Butter, unsalted","Cream Cheese","Swiss Cheese","Greek yogurt, low fat",
            "Seeds, pumpkin and squash, dried","Sesame seeds, dried","Sunflower seeds, dried",
            "Pistachio, raw","Peanuts","Almonds","Cashews","Hazelnuts",
            "Red Beans, canned, solids and liquids","Black Beans, canned, drained","Peas","Mushroom, White button",
            "Salt","Honey","Sugar","Nutella spread","Chocolate, dark, 70-85%","Chocolate","Oil, Sunflower",
            "Sesame Oil","Pork Lard","Soy sauce made from soy and wheat(shoyu)","Oyster Sauce","Oil, Olive",
            "Salsa Tex Mex","Regular mayonnaise","Tomato sauce, canned","Tomato paste"};

    Button bt_foodLog, bt_nutriGoal, bt_addFood;
    EditText et_typeGrams;
    TextView tv_itemsDescription;
    ListView lv_showItems;
    ArrayAdapter logsArrayAdapter;
    ArrayAdapter goalsArrayAdapter;
    DatabaseHelper databaseHelper;

    Day day = new Day();
    Meal meal = new Meal("Masa", new ArrayList<>());


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_daily_log);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        AutoCompleteTextView et_typeFood = findViewById(R.id.et_typeFood);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(DailyLog.this,
                android.R.layout.simple_spinner_dropdown_item,
                foodNames);
        et_typeFood.setAdapter(adapter);



        bt_addFood = findViewById(R.id.bt_addFood);
        bt_nutriGoal = findViewById(R.id.bt_nutriGoal);
        bt_foodLog = findViewById(R.id.bt_foodLog);
        et_typeGrams = findViewById(R.id.et_typeGrams);
        tv_itemsDescription = findViewById(R.id.tv_itemsDescription);
        lv_showItems = findViewById(R.id.lv_showItems);

        PrecreateDB.copyDB(this);
        databaseHelper = new DatabaseHelper(DailyLog.this);
        Foods.allFoods = databaseHelper.getAllFoods();

        bt_addFood.setOnClickListener(v -> {

            LocalDate localDate = null;
            String date = null;

                localDate = LocalDate.now();
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
                date = formatter.format(localDate);


            String foodTyped = "";
            int gramsTyped = 0;
            try {
                foodTyped = et_typeFood.getText().toString();
                gramsTyped = Integer.parseInt(et_typeGrams.getText().toString());

                if(!(Foods.getByName(foodTyped)==null)) {

                    meal.addIngredient(new Ingredient(Foods.getByName(foodTyped), gramsTyped));

                    DatabaseHelper databaseHelper = new DatabaseHelper(DailyLog.this);

                    databaseHelper.addFoodLog(foodTyped, gramsTyped, date);

                } else {
                    Toast.makeText(DailyLog.this, "Error : Food item does not exist in the database!", Toast.LENGTH_SHORT).show();
                }

            } catch (Exception e) {
                Toast.makeText(DailyLog.this, "Error : Type a food item and quantity!", Toast.LENGTH_SHORT).show();
            }

            ((EditText) findViewById(R.id.et_typeFood)).setText("");
            ((EditText) findViewById(R.id.et_typeGrams)).setText("");

        });

        bt_foodLog.setOnClickListener(v -> {
            DatabaseHelper databaseHelper1 = new DatabaseHelper(DailyLog.this);



            LocalDate localDate = null;
            String date = null;

                localDate = LocalDate.now();
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
                date = formatter.format(localDate);

            tv_itemsDescription.setText("Food Log for " + date);
            showLogsOnListView(databaseHelper1,date);
        });

        bt_nutriGoal.setOnClickListener(v -> {
            DatabaseHelper databaseHelper2 = new DatabaseHelper(DailyLog.this);



            Meal meal1 = new Meal("masaacasa", new ArrayList<>());



            LocalDate localDate = null;
            String date = null;

                localDate = LocalDate.now();
                DateTimeFormatter formatter = null;
                formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
                date = formatter.format(localDate);


            HashMap<String,Double> mapOfIngredients;
            mapOfIngredients = databaseHelper2.getLogsForDailySummary(date);
            for(var entry : mapOfIngredients.entrySet()){

                if(entry.getKey() != null) {
                    meal1.addIngredient(new Ingredient(Foods.getByName(entry.getKey()), entry.getValue()));
                }
            }

            ArrayList<String> goalsArray = new ArrayList<>();

            goalsArray.add("Protein:         " + String.format("%.0f",meal1.getMacros().getProtein()) + " grams ");
            goalsArray.add("Carbohydrates:   " + String.format("%.0f",meal1.getMacros().getCarbohydrate()) + " grams");
            goalsArray.add("Fats:            " + String.format("%.0f",meal1.getMacros().getFat()) + " grams");
            goalsArray.add("Calories:        " + String.format("%.0f",meal1.getMacros().getKcal()) + " kilocalories");
            goalsArray.add("Calcium:         " + String.format("%.0f",meal1.getMicros().getMicronutrients().get(Micronutrient.CALCIUM)) + " milligrams" + getPercentage(meal1,Micronutrient.CALCIUM));
            goalsArray.add("Iron:            " + String.format("%.2f",meal1.getMicros().getMicronutrients().get(Micronutrient.IRON)) + " milligrams" + getPercentage(meal1,Micronutrient.IRON));
            goalsArray.add("Magnesium:       " + String.format("%.1f",meal1.getMicros().getMicronutrients().get(Micronutrient.MAGNESIUM)) + " milligrams" + getPercentage(meal1,Micronutrient.MAGNESIUM));
            goalsArray.add("Phosphorus:      " + String.format("%.0f",meal1.getMicros().getMicronutrients().get(Micronutrient.PHOSPHORUS)) + " milligrams" + getPercentage(meal1,Micronutrient.PHOSPHORUS));
            goalsArray.add("Potassium:       " + String.format("%.0f",meal1.getMicros().getMicronutrients().get(Micronutrient.POTASSIUM)) + " milligrams" + getPercentage(meal1,Micronutrient.POTASSIUM) );
            goalsArray.add("Sodium:          " + String.format("%.0f",meal1.getMicros().getMicronutrients().get(Micronutrient.SODIUM)) + " milligrams" + getPercentage(meal1,Micronutrient.SODIUM));
            goalsArray.add("Zinc:            " + String.format("%.2f",meal1.getMicros().getMicronutrients().get(Micronutrient.ZINC)) + " milligrams" + getPercentage(meal1,Micronutrient.ZINC));
            goalsArray.add("Copper:          " + String.format("%.4f",meal1.getMicros().getMicronutrients().get(Micronutrient.COPPER)) + " milligrams" + getPercentage(meal1,Micronutrient.COPPER));
            goalsArray.add("Manganese:       " + String.format("%.3f",meal1.getMicros().getMicronutrients().get(Micronutrient.MANGANESE)) + " milligrams" + getPercentage(meal1,Micronutrient.MANGANESE));
            goalsArray.add("Iodine:          " + String.format("%.4f",meal1.getMicros().getMicronutrients().get(Micronutrient.IODINE)) + " milligrams" + getPercentage(meal1,Micronutrient.IODINE));
            goalsArray.add("Selenium:        " + String.format("%.4f",meal1.getMicros().getMicronutrients().get(Micronutrient.SELENIUM)) + " milligrams" + getPercentage(meal1,Micronutrient.SELENIUM));
            goalsArray.add("Vitamin C:       " + String.format("%.2f",meal1.getMicros().getMicronutrients().get(Micronutrient.VITAMIN_C)) + " milligrams" + getPercentage(meal1,Micronutrient.VITAMIN_C));
            goalsArray.add("Thiamine (B1):   " + String.format("%.3f",meal1.getMicros().getMicronutrients().get(Micronutrient.VITAMIN_B1_THIAMINE)) + " milligrams" + getPercentage(meal1,Micronutrient.VITAMIN_B1_THIAMINE));
            goalsArray.add("Riboflavin (B2): " + String.format("%.3f",meal1.getMicros().getMicronutrients().get(Micronutrient.VITAMIN_B2_RIBOFLAVIN)) + " milligrams" + getPercentage(meal1,Micronutrient.VITAMIN_B2_RIBOFLAVIN));
            goalsArray.add("Niacin (B3):     " + String.format("%.2f",meal1.getMicros().getMicronutrients().get(Micronutrient.VITAMIN_B3_NIACIN)) + " milligrams" + getPercentage(meal1,Micronutrient.VITAMIN_B3_NIACIN));
            goalsArray.add("Vitamin B5:      " + String.format("%.4f",meal1.getMicros().getMicronutrients().get(Micronutrient.VITAMIN_B5_PANTOTHENIC_ACID)) + " milligrams" + getPercentage(meal1,Micronutrient.VITAMIN_B5_PANTOTHENIC_ACID));
            goalsArray.add("Vitamin B6:      " + String.format("%.3f",meal1.getMicros().getMicronutrients().get(Micronutrient.VITAMIN_B6_PYRIDOXINE)) + " milligrams" + getPercentage(meal1,Micronutrient.VITAMIN_B6_PYRIDOXINE));
            goalsArray.add("Biotin:          " + String.format("%.4f",meal1.getMicros().getMicronutrients().get(Micronutrient.VITAMIN_B7_BIOTIN)) + " milligrams" + getPercentage(meal1,Micronutrient.VITAMIN_B7_BIOTIN));
            goalsArray.add("Folic Acid:      " + String.format("%.3f",meal1.getMicros().getMicronutrients().get(Micronutrient.VITAMIN_B9_FOLATE)) + " milligrams" + getPercentage(meal1,Micronutrient.VITAMIN_B9_FOLATE));
            goalsArray.add("Choline:         " + String.format("%.1f",meal1.getMicros().getMicronutrients().get(Micronutrient.CHOLINE)) + " milligrams" + getPercentage(meal1,Micronutrient.CHOLINE));
            goalsArray.add("Vitamin B12:     " + String.format("%.4f",meal1.getMicros().getMicronutrients().get(Micronutrient.VITAMIN_B12_COBALAMIN)) + " milligrams" + getPercentage(meal1,Micronutrient.VITAMIN_B12_COBALAMIN));
            goalsArray.add("Vitamin A:       " + String.format("%.4f",meal1.getMicros().getMicronutrients().get(Micronutrient.VITAMIN_A)) + " milligrams" + getPercentage(meal1,Micronutrient.VITAMIN_A));
            goalsArray.add("Vitamin E:       " + String.format("%.2f",meal1.getMicros().getMicronutrients().get(Micronutrient.VITAMIN_E)) + " milligrams" + getPercentage(meal1,Micronutrient.VITAMIN_E));
            goalsArray.add("Vitamin D:       " + String.format("%.4f",meal1.getMicros().getMicronutrients().get(Micronutrient.VITAMIN_D)) + " milligrams" + getPercentage(meal1,Micronutrient.VITAMIN_D));
            goalsArray.add("Vitamin K:       " + String.format("%.4f",meal1.getMicros().getMicronutrients().get(Micronutrient.VITAMIN_K)) + " milligrams" + getPercentage(meal1,Micronutrient.VITAMIN_K));
            goalsArray.add("Fiber:           " + String.format("%.0f",meal1.getMacros().getFiber()) + " grams");

            goalsArrayAdapter = new ArrayAdapter<String>(DailyLog.this, android.R.layout.simple_list_item_1,goalsArray);
            lv_showItems.setAdapter(goalsArrayAdapter);

            tv_itemsDescription.setText("Daily goals for " + date);

        });

    }

    private void showLogsOnListView(DatabaseHelper databaseHelper, String date) {
        logsArrayAdapter = new ArrayAdapter<String>(DailyLog.this, android.R.layout.simple_list_item_1, databaseHelper.getLogs(date));
        lv_showItems.setAdapter(logsArrayAdapter);
    }

    private String getPercentage(Meal meal,Micronutrient micronutrient){
        return String.format("%" + 10 + ".0f%%", meal.getMicros().getMicronutrients().get(micronutrient) / Micros.requirements.get(micronutrient) * 100);
    }
}