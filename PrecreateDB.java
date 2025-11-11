package com.example.tigernutritionandroid;

import android.content.Context;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

public class PrecreateDB {
    public static void copyDB(Context context){
        String destPath = "data/data/" + context.getPackageName() + "/databases";
        String destPathWithFileName =  destPath + "/nutrition.db";
        File fPath = new File(destPath);
        File fPathWithName = new File(destPathWithFileName);
        if(!fPath.exists()){
            fPath.mkdirs();
            try {
                rawCopy(context.getAssets().open("nutrition.db"), new FileOutputStream(destPathWithFileName));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        } else {
            if(!fPathWithName.exists()){
                try {
                    rawCopy(context.getAssets().open("nutrition.db"), new FileOutputStream(destPathWithFileName));
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    private static void rawCopy(InputStream nutrition, FileOutputStream fileOutputStream) throws IOException {
        byte[] buffer = new byte[1024];
        int length;
        while((length = nutrition.read(buffer)) > 0){
            fileOutputStream.write(buffer,0,length);
        }
        nutrition.close();
        fileOutputStream.close();
    }
}
