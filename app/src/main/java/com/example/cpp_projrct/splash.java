package com.example.cpp_projrct;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.Window;

public class splash extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        Window w = getWindow();
        Thread splashThread=new Thread(){
            @Override
            public void run() {
                {
                    try {
                        sleep(3000);
                        Intent i = new Intent(splash.this, OTP.class);
                        startActivity(i);
                    } catch (Exception e) {
                        System.out.println("Error" + e);
                    }
                }
                super.run();
            }};
        splashThread.start();
    }
}