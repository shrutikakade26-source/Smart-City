package com.example.cpp_projrct;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;

public class homepage extends AppCompatActivity {
    ImageButton city,hotel,shopping,hospital,fort,utility,education,gov,park,library;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_homepage);
        city = (ImageButton) findViewById(R.id.city);
        hotel = (ImageButton) findViewById(R.id.hotel);
        shopping = (ImageButton) findViewById(R.id.shopping);
        hospital = (ImageButton) findViewById(R.id.hospital);
        fort = (ImageButton) findViewById(R.id.fort);
        utility = (ImageButton) findViewById(R.id.utility);
        education = (ImageButton) findViewById(R.id.education);
        gov= (ImageButton) findViewById(R.id.gov);
        park = (ImageButton) findViewById(R.id.park);
        library = (ImageButton) findViewById(R.id.libraray);
        hotel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i4 = new Intent(homepage.this, Hotels.class);
                startActivity(i4);
            }
        });
        city.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i4 = new Intent(homepage.this, City.class);
                startActivity(i4);
            }
        });
        shopping.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i4 = new Intent(homepage.this, Shopping.class);
                startActivity(i4);
            }
        });
        hospital.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i4 = new Intent(homepage.this, Hospitals.class);
                startActivity(i4);
            }
        });
        fort.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i4 = new Intent(homepage.this, Fort.class);
                startActivity(i4);
            }
        });
        utility.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i4 = new Intent(homepage.this, utilitylocator.class);
                startActivity(i4);
            }
        });
        education.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i4 = new Intent(homepage.this, education.class);
                startActivity(i4);
            }
        });
        gov.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i4 = new Intent(homepage.this, governmentoffices.class);
                startActivity(i4);
            }
        });
        park.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i4 = new Intent(homepage.this, parks.class);
                startActivity(i4);
            }
        });
        library.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i4 = new Intent(homepage.this, library.class);
                startActivity(i4);
            }
        });
    }
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater m = getMenuInflater();
        m.inflate(R.menu.homepagemenu, menu);
        return true;
    }
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int r = item.getItemId();
        if (r == R.id.login) {
            Intent i1 = new Intent(homepage.this, Login.class);
            startActivity(i1);
        } else if (r == R.id.sign) {
            Intent i = new Intent(homepage.this, Signup.class);
            startActivity(i);
        } else if (r == R.id.contact) {
            Intent i2 = new Intent(homepage.this, Contactus.class);
            startActivity(i2);
        } else if (r == R.id.feedback) {
            Intent i4 = new Intent(homepage.this, Feedback.class);
            startActivity(i4);
        }
        return super.onOptionsItemSelected(item);
    }
}