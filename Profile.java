package com.example.tigernutritionandroid;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Profile extends AppCompatActivity {

    EditText et_typeActivityLevel, et_typeAge, et_typeWeight, et_typeGender, et_typeHeight,
            et_nutritionalGoal, et_prefferedFoods;
    Button bt_save;

    SharedPreferences sp;
    String weight, age, activityLevel, gender, height, nutritionalGoal, prefferedFoods;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_profile);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        et_typeActivityLevel = findViewById(R.id.et_typeActivityLevel);
        et_typeAge = findViewById(R.id.et_typeAge);
        et_typeWeight = findViewById(R.id.et_typeWeight);
        et_typeGender = findViewById(R.id.et_typeGender);
        et_typeHeight = findViewById(R.id.et_typeHeight);
        et_nutritionalGoal = findViewById(R.id.et_nutritionalGoal);
        et_prefferedFoods = findViewById(R.id.et_prefferedFoods);
        bt_save = findViewById(R.id.bt_save);

        sp = getSharedPreferences("MyPrefs", MODE_PRIVATE);

        et_typeWeight.setText(sp.getString("weight", ""));
        et_typeAge.setText(sp.getString("age", ""));
        et_typeActivityLevel.setText(sp.getString("activityLevel", ""));
        et_typeGender.setText(sp.getString("gender", ""));
        et_typeHeight.setText(sp.getString("height", ""));
        et_nutritionalGoal.setText(sp.getString("nutritionalGoal", ""));
        et_prefferedFoods.setText(sp.getString("prefferedFoods", ""));

        bt_save.setOnClickListener(v -> {
            try {
                weight = et_typeWeight.getText().toString();
                age = et_typeAge.getText().toString();
                activityLevel = et_typeActivityLevel.getText().toString();
                gender = et_typeGender.getText().toString();
                height = et_typeHeight.getText().toString();
                nutritionalGoal = et_nutritionalGoal.getText().toString();
                prefferedFoods = et_prefferedFoods.getText().toString();

            } catch (Exception e){
                Toast.makeText(this, "Enter values for all the fields!", Toast.LENGTH_SHORT).show();
            }

            et_typeGender.setText("");
            et_typeWeight.setText("");
            et_typeAge.setText("");
            et_typeActivityLevel.setText("");
            et_typeHeight.setText("");
            et_nutritionalGoal.setText("");
            et_prefferedFoods.setText("");

            if(weight != null && age != null && activityLevel != null && gender != null &&
                    height != null && nutritionalGoal != null && prefferedFoods != null) {
                SharedPreferences.Editor editor = sp.edit();
                editor.putString("weight", weight);
                editor.putString("age", age);
                editor.putString("activityLevel", activityLevel);
                editor.putString("gender", gender);
                editor.putString("height", height);
                editor.putString("nutritionalGoal", nutritionalGoal);
                editor.putString("prefferedFoods", prefferedFoods);
                editor.apply();
                Toast.makeText(this, "Saved!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}