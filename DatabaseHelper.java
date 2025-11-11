package com.example.tigernutritionandroid;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Pair;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import kotlin.contracts.ConditionalEffect;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "nutrition.db";

    private final Context context;
    private SQLiteDatabase database;

    public static final String FOOD_TABLE = "FOODS";
    public static final String FOOD_NAME_COLUMN = "Name";
    public static final String QUANTITY_COLUMN = "QUANTITY";
    public static final String PROTEIN_COLUMN = "PROTEIN";
    public static final String CARBOHYDRATE_COLUMN = "CARBOHYDRATE";
    public static final String FAT_COLUMN = "FAT";
    public static final String GOALS_DAILY_TABLE = "GOALS_DAILY";
    public static final String DAILY_FOOD_LOG_TABLE = "DAILY_FOOD_LOG";

    public DatabaseHelper( Context context) {
            super(context, DB_NAME, null, 1);
            this.context = context;
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

    }



    public void addFoodLog(String foodName, int grams, String date){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();

        cv.put("Quantity",grams);
        cv.put("Food",foodName);
        cv.put("Date",date);

        db.insert(DAILY_FOOD_LOG_TABLE,null,cv);
    }

    public void addDailySummary(String date, Macros macros, Micros micros) {

        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();

        cv.put("Date", date);
        cv.put(PROTEIN_COLUMN, macros.getProtein());
        cv.put(CARBOHYDRATE_COLUMN, macros.getCarbohydrate());
        cv.put(FAT_COLUMN, macros.getFat());
        cv.put("Ca", micros.getMicronutrients().get(Micronutrient.CALCIUM));
        cv.put("Fe", micros.getMicronutrients().get(Micronutrient.IRON));
        cv.put("Mg", micros.getMicronutrients().get(Micronutrient.MAGNESIUM));
        cv.put("P", micros.getMicronutrients().get(Micronutrient.PHOSPHORUS));
        cv.put("K", micros.getMicronutrients().get(Micronutrient.POTASSIUM));
        cv.put("Na", micros.getMicronutrients().get(Micronutrient.SODIUM));
        cv.put("Zn", micros.getMicronutrients().get(Micronutrient.ZINC));
        cv.put("Cu", micros.getMicronutrients().get(Micronutrient.COPPER));
        cv.put("Mn", micros.getMicronutrients().get(Micronutrient.MANGANESE));
        cv.put("I", micros.getMicronutrients().get(Micronutrient.IODINE));
        cv.put("Se", micros.getMicronutrients().get(Micronutrient.SELENIUM));
        cv.put("VitC", micros.getMicronutrients().get(Micronutrient.VITAMIN_C));
        cv.put("Thia", micros.getMicronutrients().get(Micronutrient.VITAMIN_B1_THIAMINE));
        cv.put("Ribo", micros.getMicronutrients().get(Micronutrient.VITAMIN_B2_RIBOFLAVIN));
        cv.put("Niac", micros.getMicronutrients().get(Micronutrient.VITAMIN_B3_NIACIN));
        cv.put("Pant", micros.getMicronutrients().get(Micronutrient.VITAMIN_B5_PANTOTHENIC_ACID));
        cv.put("VitB6", micros.getMicronutrients().get(Micronutrient.VITAMIN_B6_PYRIDOXINE));
        cv.put("Biot", micros.getMicronutrients().get(Micronutrient.VITAMIN_B7_BIOTIN));
        cv.put("Fola", micros.getMicronutrients().get(Micronutrient.VITAMIN_B9_FOLATE));
        cv.put("Chol", micros.getMicronutrients().get(Micronutrient.CHOLINE));
        cv.put("VitB12", micros.getMicronutrients().get(Micronutrient.VITAMIN_B12_COBALAMIN));
        cv.put("VitA", micros.getMicronutrients().get(Micronutrient.VITAMIN_A));
        cv.put("VitE", micros.getMicronutrients().get(Micronutrient.VITAMIN_E));
        cv.put("VitD", micros.getMicronutrients().get(Micronutrient.VITAMIN_D));
        cv.put("VitK", micros.getMicronutrients().get(Micronutrient.VITAMIN_K));

        db.insert(GOALS_DAILY_TABLE,null,cv);
    }
    public void addFood(Foods food) {

        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();

        cv.put(FOOD_NAME_COLUMN, food.getName());
        cv.put(QUANTITY_COLUMN, food.getQuantity());
        cv.put(PROTEIN_COLUMN, food.getMacros().getProtein());
        cv.put("CARBS", food.getMacros().getCarbohydrate());
        cv.put(FAT_COLUMN, food.getMacros().getFat());
        cv.put("Ca", food.getMicros().getMicronutrients().get(Micronutrient.CALCIUM));
        cv.put("Fe", food.getMicros().getMicronutrients().get(Micronutrient.IRON));
        cv.put("Mg", food.getMicros().getMicronutrients().get(Micronutrient.MAGNESIUM));
        cv.put("P", food.getMicros().getMicronutrients().get(Micronutrient.PHOSPHORUS));
        cv.put("K", food.getMicros().getMicronutrients().get(Micronutrient.POTASSIUM));
        cv.put("Na", food.getMicros().getMicronutrients().get(Micronutrient.SODIUM));
        cv.put("Zn", food.getMicros().getMicronutrients().get(Micronutrient.ZINC));
        cv.put("Cu", food.getMicros().getMicronutrients().get(Micronutrient.COPPER));
        cv.put("Mn", food.getMicros().getMicronutrients().get(Micronutrient.MANGANESE));
        cv.put("I", food.getMicros().getMicronutrients().get(Micronutrient.IODINE));
        cv.put("Se", food.getMicros().getMicronutrients().get(Micronutrient.SELENIUM));
        cv.put("VitC", food.getMicros().getMicronutrients().get(Micronutrient.VITAMIN_C));
        cv.put("Thia", food.getMicros().getMicronutrients().get(Micronutrient.VITAMIN_B1_THIAMINE));
        cv.put("Ribo", food.getMicros().getMicronutrients().get(Micronutrient.VITAMIN_B2_RIBOFLAVIN));
        cv.put("Niac", food.getMicros().getMicronutrients().get(Micronutrient.VITAMIN_B3_NIACIN));
        cv.put("Pant", food.getMicros().getMicronutrients().get(Micronutrient.VITAMIN_B5_PANTOTHENIC_ACID));
        cv.put("VitB6", food.getMicros().getMicronutrients().get(Micronutrient.VITAMIN_B6_PYRIDOXINE));
        cv.put("Biot", food.getMicros().getMicronutrients().get(Micronutrient.VITAMIN_B7_BIOTIN));
        cv.put("Fola", food.getMicros().getMicronutrients().get(Micronutrient.VITAMIN_B9_FOLATE));
        cv.put("Chol", food.getMicros().getMicronutrients().get(Micronutrient.CHOLINE));
        cv.put("VitB12", food.getMicros().getMicronutrients().get(Micronutrient.VITAMIN_B12_COBALAMIN));
        cv.put("VitA", food.getMicros().getMicronutrients().get(Micronutrient.VITAMIN_A));
        cv.put("VitE", food.getMicros().getMicronutrients().get(Micronutrient.VITAMIN_E));
        cv.put("VitD", food.getMicros().getMicronutrients().get(Micronutrient.VITAMIN_D));
        cv.put("VitK", food.getMicros().getMicronutrients().get(Micronutrient.VITAMIN_K));

        db.insert(FOOD_TABLE,null,cv);
    }

    public ArrayList<Foods> getAllFoods(){

        ArrayList<Foods> returnList = new ArrayList<>();

        String queryString = "SELECT * FROM " + FOOD_TABLE;

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(queryString,null);

        if(cursor.moveToFirst()) {
            do {
                String foodName = cursor.getString(1);
                int qty = cursor.getInt(2);
                double protein = cursor.getDouble(3);
                double carbs = cursor.getDouble(4);
                double fat = cursor.getDouble(5);
                double Ca = cursor.getDouble(6);
                double Fe = cursor.getDouble(7);
                double Mg = cursor.getDouble(8);
                double P = cursor.getDouble(9);
                double K = cursor.getDouble(10);
                double Na = cursor.getDouble(11);
                double Zn = cursor.getDouble(12);
                double Cu = cursor.getDouble(13);
                double Mn = cursor.getDouble(14);
                double I = cursor.getDouble(15);
                double Se = cursor.getDouble(16);
                double VitC = cursor.getDouble(17);
                double Thia = cursor.getDouble(18);
                double Ribo = cursor.getDouble(19);
                double Niac = cursor.getDouble(20);
                double Pant = cursor.getDouble(21);
                double VitB6 = cursor.getDouble(22);
                double Biot = cursor.getDouble(23);
                double Fola = cursor.getDouble(24);
                double Chol = cursor.getDouble(25);
                double VitB12 = cursor.getDouble(26);
                double VitA = cursor.getDouble(27);
                double VitE = cursor.getDouble(28);
                double VitD = cursor.getDouble(29);
                double VitK = cursor.getDouble(30);
                double fiber = cursor.getDouble(31);

                returnList.add(new Foods(foodName,qty,protein,carbs,fat,Ca,Fe,Mg,P,K,Na,Zn,Cu,Mn,I,Se,
                        VitC,Ribo,Thia,Niac,Pant,VitB6,Biot,Fola,Chol,VitB12,VitA,VitE,VitD,VitK,fiber));



            } while(cursor.moveToNext());
        }
        else {

        }

        cursor.close();
        db.close();
        return returnList;

    }

    public ArrayList<String> getLogs(String date){
        ArrayList<String> returnList = new ArrayList<>();

        String query = "SELECT * FROM " + DAILY_FOOD_LOG_TABLE ;

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(query,null);

        if(cursor.moveToFirst()){
            do{
                if(cursor.getString(3).equals(date)) {
                String foodNameAndQuantity = "";
                String foodName = cursor.getString(1);
                String foodQuantity = Double.toString(cursor.getDouble(2));
                foodNameAndQuantity = foodName + " : " + foodQuantity + " grams";
                returnList.add(foodNameAndQuantity);
                }
            } while(cursor.moveToNext());
        }


        cursor.close();
        db.close();
        return returnList;
    }

    public HashMap<String,Double> getLogsForDailySummary(String date){
        HashMap<String,Double> returnMap = new HashMap<>();

        String query = "SELECT * FROM " + DAILY_FOOD_LOG_TABLE ;

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(query,null);

        if(cursor.moveToFirst()){
            do{
                String foodName = cursor.getString(1);
                Double foodQuantity = cursor.getDouble(2);

                if(cursor.getString(3).equals(date)) {
                    if(returnMap.containsKey(foodName)){
                        Double qtyTotal = returnMap.get(foodName) + foodQuantity;
                        returnMap.put(foodName,qtyTotal);
                    } else {
                        returnMap.put(foodName, foodQuantity);
                    }
                }
            } while(cursor.moveToNext());
        }
        else {

        }

        cursor.close();
        db.close();
        return returnMap;
    }

    public ArrayList<String> getLogsCalendar(){
        ArrayList<String> returnList = new ArrayList<>();
        String query = "SELECT * FROM " + DAILY_FOOD_LOG_TABLE;
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(query,null);

        if(cursor.moveToFirst()){
            do{
                String str = cursor.getString(3);
                if(!returnList.contains(str)) {
                    returnList.add(str);
                }
            } while(cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return returnList;

    }


    public ArrayList<String> getGoals(String date){
        ArrayList<String> returnList = new ArrayList<>();

        String query = "SELECT * FROM " + GOALS_DAILY_TABLE ;

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(query,null);

        if(cursor.moveToLast()){
            do{
                String fullGoals = "";
                String dateGoal = cursor.getString(0);
                Double calories = cursor.getDouble(1)*4 + cursor.getDouble(2)*4
                        + cursor.getDouble(3)*9;
                String cal = String.format("%.0f",calories);
                String protein = String.format("%.0f",cursor.getDouble(1));
                String carb = getFormat0(cursor,2);
                String fat = getFormat0(cursor,3);
                String calcium = String.format("%.0f",cursor.getDouble(4));
                String iron = getFormat0(cursor,5);
                String magnesium = getFormat0(cursor,6);
                String phosphorus = getFormat0(cursor,7);
                String potassium = getFormat0(cursor,8);
                String soidum = getFormat0(cursor,9);
                String zinc = getFormat0(cursor,10);
                String copper = getFormat3(cursor,11);
                String manganese = getFormat3(cursor,12);
                String iodine = getFormatMicrograms(cursor,13);
                String selenium = getFormatMicrograms(cursor,14);
                String ascorbicAcid = getFormat0(cursor,15);
                String thiamine = String.format("%.2f",cursor.getDouble(16));
                String riboflavin = getFormat3(cursor,17);
                String niacin = getFormat1(cursor,18);
                String panthotenicAcid = getFormat3(cursor,19);
                String pyridoxine = getFormat3(cursor,20);
                String biotin = getFormatMicrograms(cursor,21);
                String folate = getFormat3(cursor,22);
                String choline = getFormat0(cursor,23);
                String cobalamine = getFormatMicrograms(cursor,24);
                String retinol = getFormatMicrograms(cursor,25);
                String tocopherol = getFormat3(cursor,26);
//                String calciferol = getFormatMicrograms(cursor,27);
                String calciferol = String.format("%.1f",cursor.getDouble(27)*1000);
                String quinone = getFormatMicrograms(cursor,28);
//                String fiber = getFormat3(cursor,29);
                fullGoals += dateGoal + ": calories = " + cal + "kcals\nprotein = " + protein + " g, fat = " + fat +
                        " g, carb = " + carb + " g, Minerals\nCa = " + calcium + " mg, Fe = " +
                        iron + " mg, Mg = " + magnesium + " mg,\nP = " + phosphorus + " mg, K = " +
                        potassium + " mg, Na = " + soidum + " mg,\nZn = " + zinc + " mg, Cu = " +
                        copper + " mg, Mn = " + manganese + " mg,\nI = " + iodine + " mcg, Se = " +
                        selenium + " mcg.\nVitamins :\nC = " + ascorbicAcid + " mg, \nB1 = " +
                        thiamine + " mg, B2 = " + riboflavin + " mg, B3 = " + niacin + " mg, \nB5 = "  +
                        panthotenicAcid + " mg, B6 = " + pyridoxine + " mg, \nB7 = " + biotin + " mcg, B9 = " +
                        folate + " mg, \nCholine = " + choline + " mg, B12 = " + cobalamine + " mcg,\nA = " +
                        retinol + " mcg, E = " + tocopherol + " mg,\nD = " + calciferol + " mcg, K = " +
                        quinone + " mcg";

                returnList.add(fullGoals);

            } while(cursor.moveToPrevious());
        }
        else {

        }

        cursor.close();
        db.close();
        return returnList;
    }

    public String getGoalsForAI(){


        String query = "SELECT * FROM " + GOALS_DAILY_TABLE ;

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(query,null);

        cursor.moveToLast();

                String fullGoals = "";
                String dateGoal = cursor.getString(0);
                Double calories = cursor.getDouble(1)*4 + cursor.getDouble(2)*4
                        + cursor.getDouble(3)*9;
                String cal = String.format("%.0f",calories);
                String protein = String.format("%.0f",cursor.getDouble(1));
                String carb = getFormat0(cursor,2);
                String fat = getFormat0(cursor,3);
                String calcium = String.format("%.0f",cursor.getDouble(4));
                String iron = getFormat0(cursor,5);
                String magnesium = getFormat0(cursor,6);
                String phosphorus = getFormat0(cursor,7);
                String potassium = getFormat0(cursor,8);
                String soidum = getFormat0(cursor,9);
                String zinc = getFormat0(cursor,10);
                String copper = getFormat3(cursor,11);
                String manganese = getFormat3(cursor,12);
                String iodine = getFormatMicrograms(cursor,13);
                String selenium = getFormatMicrograms(cursor,14);
                String ascorbicAcid = getFormat0(cursor,15);
                String thiamine = String.format("%.3f",cursor.getDouble(16));
                String riboflavin = getFormat3(cursor,17);
                String niacin = getFormat3(cursor,18);
                String panthotenicAcid = getFormat3(cursor,19);
                String pyridoxine = getFormat3(cursor,20);
                String biotin = getFormatMicrograms(cursor,21);
                String folate = getFormat3(cursor,22);
                String choline = getFormat3(cursor,23);
                String cobalamine = getFormatMicrograms(cursor,24);
                String retinol = getFormatMicrograms(cursor,25);
                String tocopherol = getFormat3(cursor,26);
                String calciferol = String.format("%.0f",cursor.getDouble(27)*1000*40);
                String quinone = getFormatMicrograms(cursor,28);

                fullGoals += dateGoal + ":\ncalories = " + cal + "kcals, protein = " + protein + " g, fat = " + fat +
                        " g, carb = " + carb + " g, Minerals\nCa = " + calcium + " mg, Fe = " +
                        iron + " mg, Mg = " + magnesium + " mg,\nP = " + phosphorus + " mg, K = " +
                        potassium + " mg, Na = " + soidum + " mg,\nZn = " + zinc + " mg, Cu = " +
                        copper + " mg, Mn = " + manganese + " mg,\nI = " + iodine + " mcg, Se = " +
                        selenium + " mcg.\nVitamins :\nC = " + ascorbicAcid + " mg, B1 = " +
                        thiamine + " mg, B2 = " + riboflavin + " mg, B3 = " + niacin + " mg, B5 = "  +
                        panthotenicAcid + " mg, B6 = " + pyridoxine + " mg, B7 = " + biotin + " mcg, B9 = " +
                        folate + " mg, Choline = " + choline + " mg, B12 = " + cobalamine + " mcg,\nA = " +
                        retinol + " mcg, E = " + tocopherol + " mg, D = " + calciferol + " IU, K = " +
                        quinone + " mcg";


        cursor.close();
        db.close();
        return fullGoals;
    }

    public String getGoalsForWeek(String date){

        String query = "SELECT * FROM " + GOALS_DAILY_TABLE ;

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(query,null);

        int c = 0;
        Double calories = 0.0, protein = 0.0, carb = 0.0, fat = 0.0, calcium = 0.0, iron = 0.0, magnesium = 0.0,
                phosphorus = 0.0, potassium = 0.0, soidum = 0.0, zinc = 0.0, copper = 0.0, manganese = 0.0,
                iodine = 0.0, selenium = 0.0, ascorbicAcid = 0.0, thiamine = 0.0, riboflavin = 0.0, niacin = 0.0,
                panthotenicAcid = 0.0, pyridoxine = 0.0, biotin = 0.0, folate = 0.0, choline = 0.0, cobalamine = 0.0,
                retinol = 0.0, tocopherol = 0.0, calciferol = 0.0, quinone = 0.0;
        String fullGoals = "";


        if(cursor.moveToLast()){
            do{
                c++;
                String dateGoal = cursor.getString(0);

                protein += cursor.getDouble(1);
                 carb += cursor.getDouble(2);
                 fat += cursor.getDouble(3);
                 calcium += cursor.getDouble(4);
                 iron += cursor.getDouble(5);
                 magnesium += cursor.getDouble(6);
                 phosphorus += cursor.getDouble(7);
                 potassium += cursor.getDouble(8);
                 soidum += cursor.getDouble(9);
                 zinc += cursor.getDouble(10);
                 copper += cursor.getDouble(11);
                 manganese += cursor.getDouble(12);
                 iodine += cursor.getDouble(13);
                 selenium += cursor.getDouble(14);
                 ascorbicAcid += cursor.getDouble(15);
                 thiamine += cursor.getDouble(16);
                 riboflavin += cursor.getDouble(17);
                 niacin += cursor.getDouble(18);
                 panthotenicAcid += cursor.getDouble(19);
                 pyridoxine += cursor.getDouble(20);
                 biotin += cursor.getDouble(21);
                 folate += cursor.getDouble(22);
                 choline += cursor.getDouble(23);
                 cobalamine += cursor.getDouble(24);
                 retinol += cursor.getDouble(25);
                 tocopherol += cursor.getDouble(26);
//                String calciferol += getFormatMicrograms(cursor,27);
                 calciferol += cursor.getDouble(27);
                 quinone += cursor.getDouble(28);
//                String fiber = getFormat3(cursor,29);




            } while(cursor.moveToPrevious() && c < 7);

            protein = protein/7;
            carb = carb/7;
            fat = fat/7;

            calcium = calcium/7;
            iron = iron/7;
            magnesium = magnesium/7;
            phosphorus = phosphorus/7;
            potassium = potassium/7;
            soidum = soidum/7;
            zinc = zinc/7;
            copper = copper/7;
            manganese = manganese/7;
            iodine = iodine/7*1000;
            selenium = selenium/7*1000;

            ascorbicAcid = ascorbicAcid/7;
            thiamine = thiamine/7;
            riboflavin = riboflavin/7;
            niacin = niacin/7;
            panthotenicAcid = panthotenicAcid/7;
            pyridoxine = pyridoxine/7;
            biotin = biotin/7*1000;
            folate = folate/7;
            choline = choline/7;
            cobalamine = cobalamine/7*1000;
            retinol = retinol/7*1000;
            tocopherol = tocopherol/7;
            calciferol = calciferol/7*1000;
            quinone = quinone/7*1000;

            calories = protein*4 + carb*4 + fat*9;


            String cal = String.format("%.0f",calories);
            String proteinStr = String.format("%.0f",protein);
            String carbStr = String.format("%.0f",carb);
            String fatStr = String.format("%.0f",fat);
            String calciumStr = String.format("%.0f",calcium);
            String ironStr = String.format("%.0f",iron);
            String magnesiumStr = String.format("%.0f",magnesium);
            String phosphorusStr = String.format("%.0f",phosphorus);
            String potassiumStr = String.format("%.0f",potassium);
            String soidumStr = String.format("%.0f",soidum);
            String zincStr = String.format("%.0f",zinc);
            String copperStr = String.format("%.2f",copper);
            String manganeseStr = String.format("%.2f",manganese);
            String iodineStr = String.format("%.0f",iodine);
            String seleniumStr = String.format("%.1f",selenium);
            String vitaminCStr = String.format("%.0f",ascorbicAcid);
            String thiamineStr = String.format("%.2f",thiamine);
            String riboflavinStr = String.format("%.2f",riboflavin);
            String niacinStr = String.format("%.1f",niacin);
            String panthotenicAcidStr = String.format("%.2f",panthotenicAcid);
            String pyridoxineStr = String.format("%.2f",pyridoxine);
            String biotinStr = String.format("%.1f",biotin);
            String folateStr = String.format("%.2f",folate);
            String cholineStr = String.format("%.0f",choline);
            String cobalamineStr = String.format("%.1f",cobalamine);
            String retinolStr = String.format("%.f",retinol);
            String tocopherolStr = String.format("%.1f",tocopherol);
            String calciferolStr = String.format("%.1f",calciferol);
            String quinoneStr = String.format("%.0f",quinone);


            fullGoals += "Calories = " + cal + "kcals\nprotein = " + proteinStr + " g, fat = " + fatStr +
                    " g, carb = " + carbStr + " g, Minerals\nCa = " + calciumStr + " mg, Fe = " +
                    ironStr + " mg, Mg = " + magnesiumStr + " mg,\nP = " + phosphorusStr + " mg, K = " +
                    potassiumStr + " mg, Na = " + soidumStr + " mg,\nZn = " + zincStr + " mg, Cu = " +
                    copperStr + " mg, Mn = " + manganeseStr + " mg,\nI = " + iodineStr + " mcg, Se = " +
                    seleniumStr + " mcg.\nVitamins :\nC = " + vitaminCStr + " mg, \nB1 = " +
                    thiamineStr + " mg, B2 = " + riboflavinStr + " mg, B3 = " + niacinStr + " mg, \nB5 = "  +
                    panthotenicAcidStr + " mg, B6 = " + pyridoxineStr + " mg, \nB7 = " + biotinStr + " mcg, B9 = " +
                    folateStr + " mg, \nCholine = " + cholineStr + " mg, B12 = " + cobalamineStr + " mcg,\nA = " +
                    retinolStr + " mcg, E = " + tocopherolStr + " mg,\nD = " + calciferolStr + " mcg, K = " +
                    quinoneStr + " mcg";
        }
        else {

        }

        cursor.close();
        db.close();
        return fullGoals;
    }



    @NonNull
    private static String getFormat0(Cursor cursor, int n) {
        return String.format("%.0f", cursor.getDouble(n));
    }

    private static String getFormat3(Cursor cursor, int n) {
        return String.format("%.2f", cursor.getDouble(n));
    }

    private static String getFormat1(Cursor cursor, int n) {
        return String.format("%.1f", cursor.getDouble(n));
    }
    private static String getFormatMicrograms(Cursor cursor, int n) {
        return String.format("%.1f", cursor.getDouble(n)*1000);
    }

}
