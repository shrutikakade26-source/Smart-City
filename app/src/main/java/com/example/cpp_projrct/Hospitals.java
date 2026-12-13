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

public class Hospitals extends AppCompatActivity {
ImageButton civil,san,prathibha,sai,satara;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hospitals);
        civil=(ImageButton)findViewById(R.id.civil);
        san=(ImageButton)findViewById(R.id.san);
        prathibha=(ImageButton)findViewById(R.id.prathibha);
        sai=(ImageButton)findViewById(R.id.sai);
        satara=(ImageButton)findViewById(R.id.satara);


        civil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i= new Intent(Hospitals.this, hospitalcivil.class);
                startActivity(i);
            }
        });
        san.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i= new Intent(Hospitals.this, Hospital_sanjeevan.class);
                startActivity(i);
            }
        });
        prathibha.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i= new Intent(Hospitals.this, Hospital_prathibha.class);
                startActivity(i);
            }
        });
        sai.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i= new Intent(Hospitals.this, Hospital_saiamrut.class);
                startActivity(i);
            }
        });
        satara.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i= new Intent(Hospitals.this, Hospital_satarahospital.class);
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