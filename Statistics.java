package com.example.tigernutritionandroid;

import android.os.Build;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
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

public class Statistics extends AppCompatActivity {

    ListView lv_logs,lv_goals;
    ArrayAdapter logsArrayAdapter,goalsArrayAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_statistics);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        lv_goals = findViewById(R.id.lv_goals);
        lv_logs = findViewById(R.id.lv_logs);




        LocalDate localDate = null;
        String date = null;

            localDate = LocalDate.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
            date = formatter.format(localDate);


        Toast.makeText(Statistics.this, "Today is " + date,Toast.LENGTH_SHORT).show();

        DatabaseHelper databaseHelper = new DatabaseHelper(Statistics.this);

        Foods.allFoods = databaseHelper.getAllFoods();

        addSats(databaseHelper.getLogsCalendar(),date);





    }

    private void addSats(ArrayList<String> logsCalendar, String date){

        DatabaseHelper databaseHelper = new DatabaseHelper(Statistics.this);

        ArrayList<String> logsArray = new ArrayList<>();

        lv_goals = findViewById(R.id.lv_goals);
        lv_logs = findViewById(R.id.lv_logs);

        for(String s : logsCalendar){

            if(!s.equals(date)){
                Meal meal1 = new Meal("meal", new ArrayList<>());
                HashMap<String,Double> mapOfIngredients;
                mapOfIngredients = databaseHelper.getLogsForDailySummary(s);
                for(var entry : mapOfIngredients.entrySet()){

                    if((entry.getKey() != null) && (Foods.getByName(entry.getKey())!= null)) {
                        String fullLog = "" + s + ": " + entry.getKey() + " = " + entry.getValue() + " grams";
                        logsArray.add(0,fullLog);
                        meal1.addIngredient(new Ingredient(Foods.getByName(entry.getKey()), entry.getValue()));
                    }


                }

                databaseHelper.addDailySummary(s, meal1.getMacros(), meal1.getMicros());

                goalsArrayAdapter = new ArrayAdapter<String>(Statistics.this, android.R.layout.simple_list_item_1,databaseHelper.getGoals(s));
                lv_goals.setAdapter(goalsArrayAdapter);

                logsArrayAdapter = new ArrayAdapter<String>(Statistics.this, android.R.layout.simple_list_item_1,logsArray);
                lv_logs.setAdapter(logsArrayAdapter);




            }

        }



    }



}