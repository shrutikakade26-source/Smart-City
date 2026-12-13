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

public class shop extends AppCompatActivity {
    ImageButton city,mitali,hiramoti,gajanan,navrang,priya;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_shop);
        city = (ImageButton) findViewById(R.id.city);
        mitali = (ImageButton) findViewById(R.id.mitali);
        hiramoti = (ImageButton) findViewById(R.id.hiramoti);
        gajanan = (ImageButton) findViewById(R.id.gajanan);
        navrang = (ImageButton) findViewById(R.id.navrang);
        priya = (ImageButton) findViewById(R.id.priya);

        city.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i=new Intent(shop.this, Shop_citycenter.class);
                startActivity(i);
            }
        });
        mitali.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i=new Intent(shop.this, Shop_mitali.class);
                startActivity(i);
            }
        });
        hiramoti.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i=new Intent(shop.this, Shop_Hiramoti.class);
                startActivity(i);
            }
        });
        gajanan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i=new Intent(shop.this, Shop_gajanan.class);
                startActivity(i);
            }
        });
        navrang.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i=new Intent(shop.this, Shop_navrang.class);
                startActivity(i);
            }
        });
        priya.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i=new Intent(shop.this, Shop_priyadarshami.class);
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