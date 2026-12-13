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

public class Fort extends AppCompatActivity {
    ImageButton ajinkya,pratap,kalyan,vasota,sajjan,chandan;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fort);
        ajinkya=(ImageButton)findViewById(R.id.ajinkya);
        pratap=(ImageButton)findViewById(R.id.pratap);
        kalyan=(ImageButton)findViewById(R.id.kalyan);
        vasota=(ImageButton)findViewById(R.id.vasota);
        sajjan=(ImageButton)findViewById(R.id.sajjan);
        chandan=(ImageButton)findViewById(R.id.chandan);
        ajinkya.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i=new Intent(Fort.this, fortajinkyatara.class);
                startActivity(i);
            }
        });
        pratap.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i=new Intent(Fort.this, fortpratapgad.class);
                startActivity(i);
            }
        });
        kalyan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i=new Intent(Fort.this, fortkalyangad.class);
                startActivity(i);
            }
        });
        vasota.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i=new Intent(Fort.this, fortvasota.class);
                startActivity(i);
            }
        });
        sajjan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i=new Intent(Fort.this, fortSajjangad.class);
                startActivity(i);
            }
        });
        chandan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i=new Intent(Fort.this, fortchandan.class);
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