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

public class Banks extends AppCompatActivity {
ImageButton sbi,icici,idbi,rayat,axis,hdfc;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_banks);
        sbi=(ImageButton) findViewById(R.id.sbi);
        icici=(ImageButton) findViewById(R.id.icici);
        idbi=(ImageButton) findViewById(R.id.idbi);
        rayat=(ImageButton) findViewById(R.id.rayat);
        axis=(ImageButton) findViewById(R.id.axis);
        hdfc=(ImageButton) findViewById(R.id.hdfc);

        sbi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i= new Intent(Banks.this, Bank_Sbi.class);
                startActivity(i);
            }
        });
        icici.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i= new Intent(Banks.this, Bank_ICICI.class);
                startActivity(i);
            }
        });
        idbi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i= new Intent(Banks.this, Bank_IDBI.class);
                startActivity(i);
            }
        });
        rayat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i= new Intent(Banks.this, Bank_Royalsevak.class);
                startActivity(i);
            }
        });
        axis.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i= new Intent(Banks.this, Bank_axis.class);
                startActivity(i);
            }
        });
        hdfc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i= new Intent(Banks.this, Bank_Hdfc.class);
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