package com.example.cpp_projrct;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageButton;

public class Fuel_station extends AppCompatActivity {
ImageButton shivraj,indianoil,badhiye,bharat,hindustan,trimurti;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fuel_station);
        shivraj=(ImageButton) findViewById(R.id.shivraj);
        indianoil=(ImageButton) findViewById(R.id.indianoil);
        badhiye=(ImageButton) findViewById(R.id.badhiye);
        bharat=(ImageButton) findViewById(R.id.bharat);
        hindustan=(ImageButton) findViewById(R.id.hindustan);
        trimurti=(ImageButton) findViewById(R.id.trimurti);
        shivraj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i=new Intent(Fuel_station.this, Petrol_Shivraj.class);
                startActivity(i);
            }
        });
        indianoil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i=new Intent(Fuel_station.this, Petrol_Indianoil.class);
                startActivity(i);
            }
        });
        badhiye.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i=new Intent(Fuel_station.this, Petrol_Badhiye.class);
                startActivity(i);
            }
        });
        bharat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i=new Intent(Fuel_station.this, Petrol_Bharat.class);
                startActivity(i);
            }
        });
        hindustan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i=new Intent(Fuel_station.this, Petrol_Hindustan.class);
                startActivity(i);
            }
        });
        trimurti.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i=new Intent(Fuel_station.this, Petrol_Trimurti.class);
                startActivity(i);
            }
        });

        ActionBar actionBar = getSupportActionBar();
        actionBar.setDisplayHomeAsUpEnabled(true);
    }
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        switch (item.getItemId()) {
            case android.R.id.home:
                this.finish();
                return true;
        }
        return super.onOptionsItemSelected(item);

    }
}