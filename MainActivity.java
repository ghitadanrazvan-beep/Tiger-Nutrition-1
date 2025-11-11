package com.example.tigernutritionandroid;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {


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
    Day today = new Day();
    Meal m1 = new Meal("masa doi", new ArrayList<>());

    DatabaseHelper databaseHelper;

//    Foods Tuna;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        AutoCompleteTextView completeTextView = findViewById(R.id.autoCompleteTextView);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(MainActivity.this,
                android.R.layout.simple_spinner_dropdown_item,
                foodNames);
        completeTextView.setAdapter(adapter);

        PrecreateDB.copyDB(this);
        databaseHelper = new DatabaseHelper(MainActivity.this);
        Foods.allFoods = databaseHelper.getAllFoods();

    }

    public void addMeal(View v) {




        try {


            String food = ((EditText) findViewById(R.id.autoCompleteTextView)).getText().toString();
            double grams = Double.parseDouble(((EditText) findViewById(R.id.editTextNumber)).getText().toString());



            m1.addIngredient(new Ingredient(Foods.getByName(food), grams));
        }catch (Exception e){
            Toast.makeText(MainActivity.this, "Error : Type a food item and quantity!", Toast.LENGTH_SHORT).show();
        }

        ((EditText) findViewById(R.id.autoCompleteTextView)).setText("");
        ((EditText) findViewById(R.id.editTextNumber)).setText("");




        ((TextView) findViewById(R.id.textView)).setText(String.format("%.0f", m1.getMacros().getKcal()));
        ((TextView) findViewById(R.id.textView2)).setText(String.format("%.0f", m1.getMacros().getProtein()));
        ((TextView) findViewById(R.id.textView3)).setText(String.format("%.0f", m1.getMacros().getCarbohydrate()));
        ((TextView) findViewById(R.id.textView4)).setText(String.format("%.0f", m1.getMacros().getFat()));
        ((TextView) findViewById(R.id.textView5)).setText(String.format("%.0f", m1.getMicros().getMicronutrients().get(Micronutrient.CALCIUM)));
        ((TextView) findViewById(R.id.textView6)).setText(String.format("%.2f", m1.getMicros().getMicronutrients().get(Micronutrient.IRON)));
        ((TextView) findViewById(R.id.textView7)).setText(String.format("%.1f", m1.getMicros().getMicronutrients().get(Micronutrient.MAGNESIUM)));
        ((TextView) findViewById(R.id.textView8)).setText(String.format("%.0f", m1.getMicros().getMicronutrients().get(Micronutrient.PHOSPHORUS)));
        ((TextView) findViewById(R.id.textView13)).setText(String.format("%.0f", m1.getMicros().getMicronutrients().get(Micronutrient.POTASSIUM)));
        ((TextView) findViewById(R.id.textView18)).setText(String.format("%.0f", m1.getMicros().getMicronutrients().get(Micronutrient.SODIUM)));
        ((TextView) findViewById(R.id.textView19)).setText(String.format("%.2f", m1.getMicros().getMicronutrients().get(Micronutrient.ZINC)));
        ((TextView) findViewById(R.id.textView21)).setText(String.format("%.4f", m1.getMicros().getMicronutrients().get(Micronutrient.COPPER)));
        ((TextView) findViewById(R.id.textView22)).setText(String.format("%.3f", m1.getMicros().getMicronutrients().get(Micronutrient.MANGANESE)));
        ((TextView) findViewById(R.id.textView23)).setText(String.format("%.4f", m1.getMicros().getMicronutrients().get(Micronutrient.IODINE)));
        ((TextView) findViewById(R.id.textView24)).setText(String.format("%.4f", m1.getMicros().getMicronutrients().get(Micronutrient.SELENIUM)));


        ((TextView) findViewById(R.id.textView9)).setText(String.format("%.2f", m1.getMicros().getMicronutrients().get(Micronutrient.VITAMIN_C)));
        ((TextView) findViewById(R.id.textView10)).setText(String.format("%.3f", m1.getMicros().getMicronutrients().get(Micronutrient.VITAMIN_B1_THIAMINE)));
        ((TextView) findViewById(R.id.textView11)).setText(String.format("%.3f", m1.getMicros().getMicronutrients().get(Micronutrient.VITAMIN_B2_RIBOFLAVIN)));
        ((TextView) findViewById(R.id.textView12)).setText(String.format("%.2f", m1.getMicros().getMicronutrients().get(Micronutrient.VITAMIN_B3_NIACIN)));
        ((TextView) findViewById(R.id.textView25)).setText(String.format("%.4f", m1.getMicros().getMicronutrients().get(Micronutrient.VITAMIN_B5_PANTOTHENIC_ACID)));
        ((TextView) findViewById(R.id.textView30)).setText(String.format("%.3f", m1.getMicros().getMicronutrients().get(Micronutrient.VITAMIN_B6_PYRIDOXINE)));
        ((TextView) findViewById(R.id.textView26)).setText(String.format("%.4f", m1.getMicros().getMicronutrients().get(Micronutrient.VITAMIN_B7_BIOTIN)));
        ((TextView) findViewById(R.id.textView27)).setText(String.format("%.3f", m1.getMicros().getMicronutrients().get(Micronutrient.VITAMIN_B9_FOLATE)));
        ((TextView) findViewById(R.id.textView28)).setText(String.format("%.1f", m1.getMicros().getMicronutrients().get(Micronutrient.CHOLINE)));
        ((TextView) findViewById(R.id.textView29)).setText(String.format("%.4f", m1.getMicros().getMicronutrients().get(Micronutrient.VITAMIN_B12_COBALAMIN)));
        ((TextView) findViewById(R.id.textView31)).setText(String.format("%.4f", m1.getMicros().getMicronutrients().get(Micronutrient.VITAMIN_A)));
        ((TextView) findViewById(R.id.textView32)).setText(String.format("%.2f", m1.getMicros().getMicronutrients().get(Micronutrient.VITAMIN_E)));
        ((TextView) findViewById(R.id.textView33)).setText(String.format("%.4f", m1.getMicros().getMicronutrients().get(Micronutrient.VITAMIN_D)));
        ((TextView) findViewById(R.id.textView34)).setText(String.format("%.4f", m1.getMicros().getMicronutrients().get(Micronutrient.VITAMIN_K)));


        ((TextView) findViewById(R.id.textView14)).setText(String.format("%.0f %%", m1.getMicros().getMicronutrients().get(Micronutrient.CALCIUM) / Micros.requirements.get(Micronutrient.CALCIUM) * 100));
        ((TextView) findViewById(R.id.textView16)).setText(String.format("%.0f %%", m1.getMicros().getMicronutrients().get(Micronutrient.IRON) / Micros.requirements.get(Micronutrient.IRON) * 100));
        ((TextView) findViewById(R.id.textView15)).setText(String.format("%.0f %%", m1.getMicros().getMicronutrients().get(Micronutrient.MAGNESIUM) / Micros.requirements.get(Micronutrient.MAGNESIUM) * 100));
        ((TextView) findViewById(R.id.textView17)).setText(String.format("%.0f %%", m1.getMicros().getMicronutrients().get(Micronutrient.PHOSPHORUS) / Micros.requirements.get(Micronutrient.PHOSPHORUS) * 100));
        ((TextView) findViewById(R.id.textView20)).setText(String.format("%.0f %%", m1.getMicros().getMicronutrients().get(Micronutrient.POTASSIUM) / Micros.requirements.get(Micronutrient.POTASSIUM) * 100));
        ((TextView) findViewById(R.id.textView35)).setText(String.format("%.0f %%", m1.getMicros().getMicronutrients().get(Micronutrient.SODIUM) / Micros.requirements.get(Micronutrient.SODIUM) * 100));
        ((TextView) findViewById(R.id.textView36)).setText(String.format("%.0f %%", m1.getMicros().getMicronutrients().get(Micronutrient.ZINC) / Micros.requirements.get(Micronutrient.ZINC) * 100));
        ((TextView) findViewById(R.id.textView37)).setText(String.format("%.0f %%", m1.getMicros().getMicronutrients().get(Micronutrient.COPPER) / Micros.requirements.get(Micronutrient.COPPER) * 100));
        ((TextView) findViewById(R.id.textView38)).setText(String.format("%.0f %%", m1.getMicros().getMicronutrients().get(Micronutrient.MANGANESE) / Micros.requirements.get(Micronutrient.MANGANESE) * 100));
        ((TextView) findViewById(R.id.textView39)).setText(String.format("%.0f %%", m1.getMicros().getMicronutrients().get(Micronutrient.IODINE) / Micros.requirements.get(Micronutrient.IODINE) * 100));
        ((TextView) findViewById(R.id.textView40)).setText(String.format("%.0f %%", m1.getMicros().getMicronutrients().get(Micronutrient.SELENIUM) / Micros.requirements.get(Micronutrient.SELENIUM) * 100));
        ((TextView) findViewById(R.id.textView41)).setText(String.format("%.0f %%", m1.getMicros().getMicronutrients().get(Micronutrient.VITAMIN_C) / Micros.requirements.get(Micronutrient.VITAMIN_C) * 100));
        ((TextView) findViewById(R.id.textView43)).setText(String.format("%.0f %%", m1.getMicros().getMicronutrients().get(Micronutrient.VITAMIN_B1_THIAMINE) / Micros.requirements.get(Micronutrient.VITAMIN_B1_THIAMINE) * 100));
        ((TextView) findViewById(R.id.textView44)).setText(String.format("%.0f %%", m1.getMicros().getMicronutrients().get(Micronutrient.VITAMIN_B2_RIBOFLAVIN) / Micros.requirements.get(Micronutrient.VITAMIN_B2_RIBOFLAVIN) * 100));
        ((TextView) findViewById(R.id.textView45)).setText(String.format("%.0f %%", m1.getMicros().getMicronutrients().get(Micronutrient.VITAMIN_B3_NIACIN) / Micros.requirements.get(Micronutrient.VITAMIN_B3_NIACIN) * 100));
        ((TextView) findViewById(R.id.textView46)).setText(String.format("%.0f %%", m1.getMicros().getMicronutrients().get(Micronutrient.VITAMIN_B5_PANTOTHENIC_ACID) / Micros.requirements.get(Micronutrient.VITAMIN_B5_PANTOTHENIC_ACID) * 100));
        ((TextView) findViewById(R.id.textView47)).setText(String.format("%.0f %%", m1.getMicros().getMicronutrients().get(Micronutrient.VITAMIN_B6_PYRIDOXINE) / Micros.requirements.get(Micronutrient.VITAMIN_B6_PYRIDOXINE) * 100));
        ((TextView) findViewById(R.id.textView48)).setText(String.format("%.0f %%", m1.getMicros().getMicronutrients().get(Micronutrient.VITAMIN_B7_BIOTIN) / Micros.requirements.get(Micronutrient.VITAMIN_B7_BIOTIN) * 100));
        ((TextView) findViewById(R.id.textView49)).setText(String.format("%.0f %%", m1.getMicros().getMicronutrients().get(Micronutrient.VITAMIN_B9_FOLATE) / Micros.requirements.get(Micronutrient.VITAMIN_B9_FOLATE) * 100));
        ((TextView) findViewById(R.id.textView50)).setText(String.format("%.0f %%", m1.getMicros().getMicronutrients().get(Micronutrient.CHOLINE) / Micros.requirements.get(Micronutrient.CHOLINE) * 100));
        ((TextView) findViewById(R.id.textView51)).setText(String.format("%.0f %%", m1.getMicros().getMicronutrients().get(Micronutrient.VITAMIN_B12_COBALAMIN) / Micros.requirements.get(Micronutrient.VITAMIN_B12_COBALAMIN) * 100));
        ((TextView) findViewById(R.id.textView42)).setText(String.format("%.0f %%", m1.getMicros().getMicronutrients().get(Micronutrient.VITAMIN_A) / Micros.requirements.get(Micronutrient.VITAMIN_A) * 100));
        ((TextView) findViewById(R.id.textView52)).setText(String.format("%.0f %%", m1.getMicros().getMicronutrients().get(Micronutrient.VITAMIN_E) / Micros.requirements.get(Micronutrient.VITAMIN_E) * 100));
        ((TextView) findViewById(R.id.textView53)).setText(String.format("%.0f %%", m1.getMicros().getMicronutrients().get(Micronutrient.VITAMIN_D) / Micros.requirements.get(Micronutrient.VITAMIN_D) * 100));
        ((TextView) findViewById(R.id.textView54)).setText(String.format("%.0f %%", m1.getMicros().getMicronutrients().get(Micronutrient.VITAMIN_K) / Micros.requirements.get(Micronutrient.VITAMIN_K) * 100));
        ((TextView) findViewById(R.id.tv_fiberGrams)).setText(String.format("%.0f", m1.getMacros().getFiber()));
    }
}