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

public class governmentoffices extends AppCompatActivity {
ImageButton collector,post,court,zp,rto;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_governmentoffices);
        collector=(ImageButton)findViewById(R.id.collector);
        post=(ImageButton)findViewById(R.id.post);
        court=(ImageButton)findViewById(R.id.court);
        zp=(ImageButton)findViewById(R.id.zp);
        rto=(ImageButton)findViewById(R.id.rto);
        collector.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i= new Intent(governmentoffices.this, Gov_collector.class);
                startActivity(i);
            }
        });
        post.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i= new Intent(governmentoffices.this, Gov_postoffice.class);
                startActivity(i);
            }
        });
        court.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i= new Intent(governmentoffices.this, Gov_couret.class);
                startActivity(i);
            }
        });
        zp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i= new Intent(governmentoffices.this, Gov_zp.class);
                startActivity(i);
            }
        });
        rto.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i= new Intent(governmentoffices.this, Gov_rto.class);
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