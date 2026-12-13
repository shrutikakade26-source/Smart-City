package com.example.cpp_projrct;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageButton;

public class Police_station extends AppCompatActivity {
ImageButton cyber,midc,city,taluka,shahu,traffic;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_police_station);
        cyber=(ImageButton) findViewById(R.id.cyber);
        midc=(ImageButton) findViewById(R.id.midc);
        city=(ImageButton) findViewById(R.id.city);
        taluka=(ImageButton) findViewById(R.id.taluka);
        shahu=(ImageButton) findViewById(R.id.shahu);
        traffic=(ImageButton) findViewById(R.id.traffic);

        cyber.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i= new Intent(Police_station.this, policecyber.class);
                startActivity(i);
            }
        });
        midc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i= new Intent(Police_station.this, policemidc.class);
                startActivity(i);
            }
        });
        city.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i= new Intent(Police_station.this, policesataracity.class);
                startActivity(i);
            }
        });
        taluka.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i= new Intent(Police_station.this, policesatarataluka.class);
                startActivity(i);
            }
        });
        shahu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i= new Intent(Police_station.this, policeshahupuri.class);
                startActivity(i);
            }
        });
        traffic.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i= new Intent(Police_station.this, policetraffic.class);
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