package com.example.tigernutritionandroid;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public void launchMain(View v){
        Intent i = new Intent(this,MainActivity.class);
        startActivity(i);
    }

    public void launchDailyLog(View v){
        Intent i = new Intent(this, DailyLog.class);
        startActivity(i);
    }

    public void launchStats(View v){
        Intent i = new Intent(this, Statistics.class);
        startActivity(i);
    }

    public void launchAIAssistance(View v) {
        Intent i = new Intent(this, AIAssistance.class);
        startActivity(i);
    }

    public void launchProfile(View v) {
        Intent i = new Intent(this, Profile.class);
        startActivity(i);
    }

}