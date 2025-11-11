    package com.example.tigernutritionandroid;

    import android.content.SharedPreferences;
    import android.os.Bundle;
    import android.widget.Button;
    import android.widget.EditText;
    import android.widget.TextView;
    import android.widget.Toast;

    import androidx.appcompat.app.AppCompatActivity;

    import java.util.Arrays;

    import retrofit2.Call;
    import retrofit2.Callback;
    import retrofit2.Response;

    public class AIAssistance extends AppCompatActivity {
        private static final String API_KEY = ""; // ⚠️ Use backend for real apps

        private TextView tvResponse;

        DatabaseHelper db;

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_aiassistance);

            tvResponse = findViewById(R.id.tvResponse);

            db = new DatabaseHelper(AIAssistance.this);

            ApiService apiService = RetrofitClient.getInstance(API_KEY);

            SharedPreferences sp = getSharedPreferences("MyPrefs", MODE_PRIVATE);
            String weight = sp.getString("weight", "");
            String height = sp.getString("height", "");
            String age = sp.getString("age", "");
            String activityLevel = sp.getString("activityLevel", "");
            String nutritionalGoal = sp.getString("nutritionalGoal", "");
            String prefferedFoods = sp.getString("prefferedFoods", "");
            String gender = sp.getString("gender", "");


            ChatRequest request = new ChatRequest(
                    "gpt-4o-mini",
                    Arrays.asList(
                            new Message("system", "You are a helpful nutrition assistant."),
                            new Message("user", "this is my daily intake of macronutrients" +
                                    " and micronutrients as " + db.getGoalsForAI() + " and these are my " +
                                    "height, weight, age, gender and activity level: " + height + " cm, "
                                    + weight + " kgs, "+ age + "years old, " + gender + ", "   + activityLevel +
                                    " Can you tell me if this is healthy and what nutrients are too high or too low?"),
                            new Message("user","Also, can you make me a " +
                                    "daily meal plan based on these foods i like " + prefferedFoods +
                                    "considering my nutritional goal which is " + nutritionalGoal )
                    )
            );

            apiService.getChatResponse(request).enqueue(new Callback<ChatResponse>() {
                @Override
                public void onResponse(Call<ChatResponse> call, Response<ChatResponse> response) {
                    if (response.isSuccessful() && response.body() != null) {
                        String reply = response.body()
                                .getChoices().get(0)
                                .getMessage().getContent();

                        runOnUiThread(() -> tvResponse.setText("ChatGPT: " + reply));
                    } else {
                        runOnUiThread(() -> tvResponse.setText("Error: " + response.message()));
                    }
                }

                @Override
                public void onFailure(Call<ChatResponse> call, Throwable t) {
                    runOnUiThread(() -> tvResponse.setText("Failed: " + t.getMessage()));
                }
            });
        }
    }


