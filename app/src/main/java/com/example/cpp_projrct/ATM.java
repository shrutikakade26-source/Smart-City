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

public class ATM extends AppCompatActivity {
ImageButton kotak,hdfc,icici,sbi,boi,idbi;

    @SuppressLint("MissingInflatedId")

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_atm);
        kotak=(ImageButton)findViewById(R.id.kotak);
        hdfc=(ImageButton)findViewById(R.id.hdfc);
        icici=(ImageButton)findViewById(R.id.icici);
        sbi=(ImageButton)findViewById(R.id.sbi);
        boi =(ImageButton)findViewById(R.id.boi);
        idbi=(ImageButton)findViewById(R.id.idbi);



        kotak.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(ATM.this,Atm_kotak.class);
                startActivity(i);
            }
        });
        hdfc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i= new Intent(ATM.this, Atm_Hdfc.class);
                startActivity(i);
            }
        });
        icici.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i= new Intent(ATM.this, Atm_Icici.class);
                startActivity(i);
            }
        });
        sbi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i= new Intent(ATM.this, Atm_Sbi.class);
                startActivity(i);
            }
        });
        boi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i= new Intent(ATM.this, Atm_Boi.class);
                startActivity(i);
            }
        });
        idbi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i= new Intent(ATM.this, Atm_idbi.class);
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