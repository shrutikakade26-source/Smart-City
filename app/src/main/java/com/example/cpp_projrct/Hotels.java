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

public class Hotels extends AppCompatActivity {
    ImageButton preeti,manas,fern,lake,chandra,maharaja,nation,sadguru,maratha;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hotels);
        preeti = (ImageButton) findViewById(R.id.preeti);
        manas = (ImageButton) findViewById(R.id.manas);
        fern = (ImageButton) findViewById(R.id.fern);
        lake = (ImageButton) findViewById(R.id.lake);
        chandra = (ImageButton) findViewById(R.id.chandra);
        maharaja = (ImageButton) findViewById(R.id.maharaja);
        nation = (ImageButton) findViewById(R.id.nation);
        sadguru = (ImageButton) findViewById(R.id.sadguru);
        maratha = (ImageButton) findViewById(R.id.maratha);

        preeti.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i=new Intent(Hotels.this, HotelPreeti.class);
                startActivity(i);
            }
        });
        manas.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i=new Intent(Hotels.this, Hotelmanas.class);
                startActivity(i);
            }
        });
        fern.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i=new Intent(Hotels.this, HotelFern.class);
                startActivity(i);
            }
        });
        lake.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i=new Intent(Hotels.this, Hotellakeview.class);
                startActivity(i);
            }
        });
        chandra.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i=new Intent(Hotels.this, HotelChandravilas.class);
                startActivity(i);
            }
        });
        maharaja.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i=new Intent(Hotels.this, HotelMaharaja.class);
                startActivity(i);
            }
        });
        nation.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i=new Intent(Hotels.this, HotelNation.class);
                startActivity(i);
            }
        });
        sadguru.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i=new Intent(Hotels.this, hotelsadguru.class);
                startActivity(i);
            }
        });
        maratha.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i=new Intent(Hotels.this, hotelmarathapalace.class);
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